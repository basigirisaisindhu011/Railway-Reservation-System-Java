
import java.util.*;
import java.io.FileWriter;


public class RailwayReservationSystem {
    private boolean adminLoggedIn = false;
    private Admin admin = new Admin();
    private List<User> users = new ArrayList<>();
    private User currentUser = null;
    private List<Train> trains=new ArrayList<>();
    private List<Ticket> tickets=new ArrayList<>();
    private int availableSeats;
    private double fare;
    private String trainType;
    public void registerUser(Scanner sc) {

    System.out.print("Enter Username: ");
    String username = sc.nextLine();

    System.out.print("Enter Password: ");
    String password = sc.nextLine();

    for(User user : users) {
        if(user.getUsername().equalsIgnoreCase(username)) {
            System.out.println("Username already exists!");
            return;
        }
    }

    users.add(new User(username, password));

    System.out.println("Registration Successful!");
}
public boolean loginUser(Scanner sc) {

    System.out.print("Enter Username: ");
    String username = sc.nextLine();

    System.out.print("Enter Password: ");
    String password = sc.nextLine();

    for(User user : users) {

        if(user.getUsername().equals(username)
                && user.getPassword().equals(password)) {

            currentUser = user;

            System.out.println("Login Successful!");
            return true;
        }
    }

    System.out.println("Invalid Credentials!");
    return false;
}

   public void adminLogin(Scanner sc) {

    System.out.print("Enter Admin Username: ");
    String username = sc.nextLine();

    System.out.print("Enter Admin Password: ");
    String password = sc.nextLine();

    if(admin.login(username, password)) {
        adminLoggedIn = true;
        System.out.println("Admin Login Successful!");
    }
    else {
        System.out.println("Invalid Admin Credentials!");
    }
}
    public RailwayReservationSystem() {
        trains.add(new Train(
        101,
        "Rajdhani Express",
        "Delhi",
        "Mumbai",
        "06:00",
        "18:30",
        5,1450,"AC"));

trains.add(new Train(
        102,
        "Shatabdi Express",
        "Delhi",
        "Lucknow",
        "08:15",
        "13:45",
        3,850,"Sleeper"));
    }
    public void addTrain(Scanner sc) {
        if(!adminLoggedIn) {
            System.out.println("Admin Login Required!");
            return;
       }

    System.out.print("Enter Train ID: ");
    int id = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter Train Name: ");
    String name = sc.nextLine();

    System.out.print("Enter Source: ");
    String source = sc.nextLine();

    System.out.print("Enter Destination: ");
    String destination = sc.nextLine();

    System.out.print("Enter Departure Time: ");
    String departureTime = sc.nextLine();

    System.out.print("Enter Arrival Time: ");
    String arrivalTime = sc.nextLine();

    System.out.print("Enter Available Seats: ");
    int seats = sc.nextInt();
    sc.nextLine();
    System.out.println("Enter fare: ");
    double fare=sc.nextDouble();
    System.out.println("Enter train type:");
    String trainType=sc.next();


    trains.add(new Train(
            id,
            name,
            source,
            destination,
            departureTime,
            arrivalTime,
            seats,
            fare,
            trainType
    ));

    System.out.println("Train Added Successfully!");
}
 public void searchTrain(String source, String destination) {

    boolean found = false;

    for (Train train : trains) {

        if (train.getSource().equalsIgnoreCase(source)
                && train.getDestination().equalsIgnoreCase(destination)) {

            System.out.println(train);
            found = true;
        }
    }

    if (!found) {
        System.out.println("No Train Found!");
    }
}
        
public void bookTicket(Scanner sc) {
    if(currentUser == null) {
            System.out.println("Please Login First!");
            return;
        }

    System.out.print("Enter Train ID: ");
    int trainId = sc.nextInt();
    sc.nextLine();

    Train selectedTrain = null;

    for (Train train : trains) {
        if (train.getTrainId() == trainId) {
            selectedTrain = train;
            break;
        }
    }
    

    if (selectedTrain == null) {
        System.out.println("Train Not Found!");
        return;
    }
    String seatNo = "S1-" +
            String.format("%02d",
            selectedTrain.getNextSeatNumber());
    if(selectedTrain.getAvailableSeats() <= 0){

    System.out.println("No Seats Available!");

    System.out.print("Enter Passenger Name: ");
    String name = sc.nextLine();

    System.out.print("Enter Age: ");
    int age = sc.nextInt();

    Passenger passenger =
            new Passenger(name, age);

    waitinglist.offer(
            new WaitingPassenger(
                    passenger,
                    selectedTrain));

    System.out.println(
            "Added to Waiting List!");

    return;
}

    

    System.out.print("Enter Passenger Name: ");
    String name = sc.nextLine();

    System.out.print("Enter Age: ");
    int age = sc.nextInt();

    Passenger passenger = new Passenger(name, age);

    long pnr = System.currentTimeMillis();

    Ticket ticket = new Ticket(
            pnr,
            passenger,
            selectedTrain,
            seatNo,
            "CONFIRMED",
            currentUser.getUsername()
    );

    tickets.add(ticket);
    

    selectedTrain.setAvailableSeats(
            selectedTrain.getAvailableSeats() - 1
    );

    System.out.println("\nTicket Booked Successfully!");
    System.out.println(ticket);
    generateTicketFile(ticket);
}

    public void viewTrains(){
        for(Train train:trains){
            System.out.println(train);
        }
    }
    public void viewTickets() {

    if (tickets.isEmpty()) {
        System.out.println("No Tickets Booked Yet!");
        return;
    }

    for (Ticket ticket : tickets) {
        System.out.println(ticket);
    }
}
  public void viewWaitingList() {

    if(waitinglist.isEmpty()){
        System.out.println(
                "Waiting List Empty");
        return;
    }

    for(WaitingPassenger wp : waitinglist){

        System.out.println(
                wp.getPassenger().getName()
                + " -> "
                + wp.getTrain().getTrainName());
    }
}
public void cancelTicket(Scanner sc){

    System.out.print("Enter PNR: ");
    long pnr = sc.nextLong();

    Ticket ticketToCancel = null;

    for(Ticket ticket : tickets){

        if(ticket.getPnr() == pnr){

            ticketToCancel = ticket;
            break;
        }
    }

    if(ticketToCancel == null){

        System.out.println(
                "Ticket Not Found");
        return;
    }

    tickets.remove(ticketToCancel);

    Train train =
            ticketToCancel.getTrain();

    train.setAvailableSeats(
            train.getAvailableSeats()+1);

    System.out.println(
            "Ticket Cancelled Successfully");

    allocateWaitingPassenger(train);
}
private void allocateWaitingPassenger(
        Train train){

    Iterator<WaitingPassenger> iterator =
            waitinglist.iterator();

    while(iterator.hasNext()){

        WaitingPassenger wp =
                iterator.next();

        if(wp.getTrain().getTrainId()
                == train.getTrainId()){

            long pnr = System.currentTimeMillis();

               String seatNo = "S1-" +
                String.format("%02d",
                train.getNextSeatNumber());

                 Ticket ticket = new Ticket(
                    pnr,
                    wp.getPassenger(),
                    train,
                    seatNo,
                    "CONFIRMED",
                    wp.getPassenger().getName()
                );
                tickets.add(ticket);
            train.setAvailableSeats(
                    train.getAvailableSeats()-1);

            iterator.remove();

            System.out.println(
                    "Waiting Passenger Confirmed!");

            System.out.println(ticket);

            break;
        }
    }
}
public void generateTicketFile(Ticket ticket) {

    try {

        FileWriter writer = new FileWriter(
                "Ticket_" + ticket.getPnr() + ".txt"
        );

        writer.write(ticket.toString());

        writer.close();

        System.out.println("Ticket File Generated!");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
public void myBookings() {

    if(currentUser == null) {
        System.out.println("Please Login First!");
        return;
    }

    boolean found = false;

    for(Ticket ticket : tickets) {

        if(ticket.getBookedBy()
                .equals(currentUser.getUsername())) {

            System.out.println(ticket);
            found = true;
        }
    }

    if(!found) {
        System.out.println("No Bookings Found!");
    }
}
public void searchTicketByPNR(Scanner sc) {

    System.out.print("Enter PNR: ");
    long pnr = sc.nextLong();

    for(Ticket ticket : tickets) {

        if(ticket.getPnr() == pnr) {

            System.out.println(ticket);
            return;
        }
    }

    System.out.println("Ticket Not Found!");
}
public void viewStatistics() {

    int totalSeats = 0;
    int availableSeats = 0;

    for(Train train : trains) {

        totalSeats += train.getAvailableSeats();
        availableSeats += train.getAvailableSeats();
    }

    System.out.println("\n===== Statistics =====");

    System.out.println(
            "Total Trains: "
            + trains.size());

    System.out.println(
            "Total Tickets Booked: "
            + tickets.size());

    System.out.println(
            "Waiting List Count: "
            + waitinglist.size());

    System.out.println(
            "Available Seats: "
            + availableSeats);
}
    

    public Queue<WaitingPassenger> waitinglist=new LinkedList<>();
}
