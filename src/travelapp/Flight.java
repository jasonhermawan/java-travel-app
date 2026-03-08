package travelapp;

public class Flight {

    private String flightNumber;
    private String origin;
    private String destination;
    private String date;
    private double price;
    private int availableSeats;

    public Flight(String flightNumber,String origin,String destination,
                  String date,double price,int seats){

        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.date = date;
        this.price = price;
        this.availableSeats = seats;
    }

    public String getFlightNumber(){ return flightNumber; }
    public String getOrigin(){ return origin; }
    public String getDestination(){ return destination; }
    public String getDate(){ return date; }
    public int getAvailableSeats(){ return availableSeats; }

    public String toString(){
        return flightNumber+" | "+origin+" -> "+destination+
                " | "+date+" | $"+price+
                " | Seats:"+availableSeats;
    }
}