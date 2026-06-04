import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RailwayReservationSystem system = new RailwayReservationSystem();
        Scanner sc=new Scanner(System.in);
        while (true) {

            System.out.println("\n===== Railway Reservation System =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Admin Login");
            System.out.println("4. View Trains");
            System.out.println("5. Search Train");
            System.out.println("6. Add Train");
            System.out.println("7. Book Ticket");
            System.out.println("8. View Tickets");
            System.out.println("9. Cancel Ticket");
            System.out.println("10. View Waiting List");
            System.out.println("11. My Bookings");
            System.out.println("12. Search Ticket by PNR");
            System.out.println("13. Statistics Dashboard");
            System.out.println("14. Exit");
            System.out.print("Enter Choice: ");

           

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                system.registerUser(sc);
                break;

                case 2:
                system.loginUser(sc);
                break;
                case 3:
                system.adminLogin(sc);
                break;

                case 4:
                    system.viewTrains();
                    break;

                case 5:

                    System.out.print("Enter Source: ");
                    String source = sc.nextLine();

                    System.out.print("Enter Destination: ");
                    String destination = sc.nextLine();

                    system.searchTrain(source, destination);
                    break;

                case 6:
                    system.addTrain(sc);
                    break;

                case 7:
                    system.bookTicket(sc);
                    break;

                case 8:
                    system.viewTickets ();
                    break;
                case 9:
                   system.cancelTicket(sc);
                   break;

                case 10:
                    system.viewWaitingList();
                    break;

                case 11:
                    system.myBookings();
                    break;
                case 12:
                    system.searchTicketByPNR(sc);
                    break;
                case 13:
                    system.viewStatistics();
                    break;
                case 14:
                    System.out.println("Thank You!");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}