import java.util.*;
public class WaitingPassenger {
    private Passenger passenger;
    private Train train;
    public WaitingPassenger(Passenger passenger, Train train) {
        this.passenger = passenger;
        this.train = train;
    }
    public Passenger getPassenger() {
        return passenger;
    }
    public Train getTrain() {
        return train;
    }
   
}