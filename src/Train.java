public class Train {
    private int trainId;
    private String trainName;
    private String source;
    private String destination;
    private String departureTime;
    private String arrivalTime;
    private int availableSeats;
    private int nextSeatNumber = 1;
    private double fare;
    private String trainType;

    public int getNextSeatNumber() {
        return nextSeatNumber++;
    }
    
    public Train(int trainId, String trainName, String source, String destination, String departureTime,
            String arrivalTime, int availableSeats,double fare,String trainType) {
        this.trainId = trainId;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.availableSeats = availableSeats;
        this.fare=fare;
        this.trainType=trainType;
    }
    public int getTrainId() {
        return trainId;
    }
    
    public String getTrainName() {
        return trainName;
    }

    public String getTrainType() {
        return trainType;
    }
    
    public String getSource() {
        return source;
    }
    
    public String getDestination() {
        return destination;
    }
    
    
    public String getDepartureTime() {
        return departureTime;
    }
    
    public String getArrivalTime() {
        return arrivalTime;
    }
    
    public int getAvailableSeats() {
        return availableSeats;
    }
    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
    
    public double getFare() {
        return fare;
    }
     @Override
    public String toString(){
        return trainId + " | " +
            trainName + " | " +
            source + " -> " +
            destination +
            " | Departure: " + departureTime +
            " | Arrival: " + arrivalTime +
            " | Seats: " + availableSeats +
            " | Fare: " + fare +
            " | Type: " + trainType;
    
}
}

