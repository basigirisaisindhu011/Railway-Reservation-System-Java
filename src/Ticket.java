public class Ticket {
    private long pnr;
    private Passenger passenger;
    private Train train;
    private String seatNumber;
    private String status;
    private String BookedBy;
    public Ticket(long pnr, Passenger passenger, Train train, String seatNumber,
              String status,String BookedBy) {
        this.pnr = pnr;
        this.passenger = passenger;
        this.train = train;
        this.seatNumber = seatNumber;
        this.status = status;
        this.BookedBy = BookedBy;
    }
     @Override
    public String toString() {
    return "=========================\n" +
           "PNR: " + pnr + "\n" +
           "Passenger: " + passenger.getName() + "\n" +
           "Train: " + train.getTrainName() + "\n" +
           "Seat No: " + seatNumber + "\n" +
           "Fare: ₹" + train.getFare() + "\n" +
           "Status: " + status + "\n" +
           "Booked By: " + BookedBy + "\n" +
           "=========================\n";
}
     public long getPnr() {
    return pnr;
}

public Train getTrain() {
    return train;
}
public String getBookedBy() {
    return BookedBy;
}
    
}
