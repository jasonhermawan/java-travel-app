package travelapp;

public final class FlightReservation extends Reservation {

    private Flight flight;
    private String passengerName;
    private String contact;

    public FlightReservation(int confirmationNumber,
                             Flight flight,
                             String passengerName,
                             String contact){

        super(confirmationNumber);
        this.flight = flight;
        this.passengerName = passengerName;
        this.contact = contact;
    }

    public String getPassengerName(){
        return passengerName;
    }

    public void display(){

        System.out.println("\nFlight Reservation");
        System.out.println("Passenger: "+passengerName);
        System.out.println("Contact: "+contact);
        System.out.println("Flight: "+flight);
        System.out.println("Confirmation #: "+confirmationNumber);
    }
}