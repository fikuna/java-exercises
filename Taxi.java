import java.util.LinkedList;
import java.util.Queue;

// Passenger class
class Passenger {
    private String name;
    private String destination;  

    public Passenger(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getDestination() {
        return destination;
    }

    
    public void requestRide(String destination, DispatchCenter dispatchCenter) {
        this.destination = destination;
        System.out.println("Passenger " + name + " requested a ride to " + destination + ".");
        dispatchCenter.addPassengerRequest(this);
    }
}


class DispatchCenter {
    private Queue<Passenger> passengerQueue;
    private Queue<Taxi> taxiQueue;

    public DispatchCenter() {
        passengerQueue = new LinkedList<>();
        taxiQueue = new LinkedList<>();
    }


    public void registerTaxi(Taxi taxi) {
        taxi.setDispatchCenter(this);
    }

    
    public void addPassengerRequest(Passenger passenger) {
        passengerQueue.add(passenger);
        tryToAssignRide();
    }

    
    public void addAvailableTaxi(Taxi taxi) {
        taxiQueue.add(taxi);
        tryToAssignRide();
    }

    
    private void tryToAssignRide() {
        while (!passengerQueue.isEmpty() && !taxiQueue.isEmpty()) {
            Passenger passenger = passengerQueue.poll();
            Taxi taxi = taxiQueue.poll();
            taxi.setAssignment(passenger, passenger.getDestination());
            System.out.println("Dispatch assigned Taxi " + taxi.getTaxiId() + " to passenger " + passenger.getName() + ".");
        }
    }

   
    public void reassignPassenger(Passenger passenger) {
        if (!taxiQueue.isEmpty()) {
            Taxi taxi = taxiQueue.poll();
            taxi.setAssignment(passenger, passenger.getDestination());
            System.out.println("Dispatch assigned Taxi " + taxi.getTaxiId() + " to passenger " + passenger.getName() + ".");
        } else {
            ((LinkedList<Passenger>) passengerQueue).addFirst(passenger);
        }
    }
}


public class Taxi {
    private String taxiId;
    private DispatchCenter dispatchCenter;
   
    private Passenger assignedPassenger;
    private String assignedDestination;

    public Taxi(String taxiId) {
        this.taxiId = taxiId;
    }

    public String getTaxiId() {
        return taxiId;
    }

    
    public void setDispatchCenter(DispatchCenter dispatchCenter) {
        this.dispatchCenter = dispatchCenter;
    }

    
    public void setAvailable(boolean available) {
        if (available) {
            System.out.println("Taxi " + taxiId + " is now available.");
            dispatchCenter.addAvailableTaxi(this);
        }
    }

    
    public void setAssignment(Passenger passenger, String destination) {
        this.assignedPassenger = passenger;
        this.assignedDestination = destination;
    }

    
    public void respondToRide(boolean accept) {
        if (assignedPassenger == null || assignedDestination == null) {
            return; 
        }
        if (accept) {
            System.out.println("Taxi " + taxiId + " accepted the ride to " + assignedDestination + ".");
        } else {
            System.out.println("Taxi " + taxiId + " rejected the ride to " + assignedDestination + ". Searching for another taxi...");
            dispatchCenter.addAvailableTaxi(this);
            dispatchCenter.reassignPassenger(assignedPassenger);
        }
        
        assignedPassenger = null;
        assignedDestination = null;
    }


    public static void main(String[] args) {
        DispatchCenter dispatchCenter = new DispatchCenter();

        Passenger alice = new Passenger("Alice");
        Passenger bob = new Passenger("Bob");

        Taxi taxi1 = new Taxi("Taxi-01");
        Taxi taxi2 = new Taxi("Taxi-02");
        Taxi taxi3 = new Taxi("Taxi-03");

        
        dispatchCenter.registerTaxi(taxi1);
        dispatchCenter.registerTaxi(taxi2);
        dispatchCenter.registerTaxi(taxi3);

        alice.requestRide("Airport", dispatchCenter);
        bob.requestRide("Downtown", dispatchCenter);

        
        taxi1.setAvailable(true);
        taxi2.setAvailable(true);
        taxi3.setAvailable(true);

        
        taxi1.respondToRide(true);  // Taxi-01 accepts ride.
        taxi2.respondToRide(false); // Taxi-02 rejects ride.
        taxi3.respondToRide(true);  // Taxi-03 accepts the reassigned ride.
    }
}
