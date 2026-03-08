package travelapp;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TravelApp {

    private List<Flight> flights = new ArrayList<>(); // Save flights data
    private List<Hotel> hotels = new ArrayList<>(); // Save hotels data
    private List<Reservation> reservations = new ArrayList<>(); // Save reservations data

    public TravelApp() {

    	// Dummy data for flights and hotels
        flights.add(new Flight("GA101","Jakarta","Bali","2026-07-10",120,20));
        flights.add(new Flight("JT202","Jakarta","Singapore","2026-07-12",150,15));
        flights.add(new Flight("SQ303","Singapore","Tokyo","2026-08-01",400,10));

        hotels.add(new Hotel(1,"Grand Bali","Bali",80));
        hotels.add(new Hotel(2,"Marina Bay Hotel","Singapore",200));
        hotels.add(new Hotel(3,"Tokyo Central","Tokyo",180));
    }

    public void searchFlights(String origin,String destination,String date,int passengers){

        System.out.println("\nAvailable Flights:");

        List<Flight> results = flights.stream()
                .filter(f -> f.getOrigin().equalsIgnoreCase(origin))
                .filter(f -> f.getDestination().equalsIgnoreCase(destination))
                .filter(f -> f.getDate().equals(date))
                .filter(f -> f.getAvailableSeats() >= passengers)
                .toList();

        if(results.isEmpty()){
            System.out.println("(no flights available)");
        } else {
            results.forEach(System.out::println);
        }
    }

    public void searchHotels(String location,String checkin,String checkout,int guests){

    	System.out.println("\nAvailable Hotels:");

        List<Hotel> results = hotels.stream()
                .filter(h -> h.getLocation().equalsIgnoreCase(location))
                .toList();

        if(results.isEmpty()){
            System.out.println("(no hotels available)");
        } else {
            results.forEach(System.out::println);
        }
    }

    public void bookFlight(String flightNumber,String passengerName,String contact){

        for (Flight f : flights) {

            if (f.getFlightNumber().equalsIgnoreCase(flightNumber)) {

                int conf = ConfirmationGenerator.generate();

                FlightReservation reservation =
                        new FlightReservation(conf,f,passengerName,contact);

                reservations.add(reservation);

                System.out.println("Flight booked successfully!");
                reservation.display();
                return;
            }
        }

        System.out.println("Flight not found.");
    }

    public void bookHotel(int hotelId,String guestName){

        for (Hotel h : hotels) {

            if (h.getHotelId() == hotelId) {

                int conf = ConfirmationGenerator.generate();

                HotelReservation reservation =
                        new HotelReservation(conf,h,guestName);

                reservations.add(reservation);

                System.out.println("Hotel booked successfully!");
                reservation.display();
                return;
            }
        }

        System.out.println("Hotel not found.");
    }

    public void viewReservations(){

        if(reservations.isEmpty()){
            System.out.println("No reservations found.");
            return;
        }

        reservations.forEach(Reservation::display);
    }

    public void cancelReservation(int confirmationNumber){

        Iterator<Reservation> iterator = reservations.iterator();

        while(iterator.hasNext()){

            Reservation res = iterator.next();

            if(res.getConfirmationNumber() == confirmationNumber){

                if(res instanceof FlightReservation fr){

                    System.out.println("Cancelling flight reservation for "
                            + fr.getPassengerName());

                } else if(res instanceof HotelReservation hr){

                    System.out.println("Cancelling hotel reservation for "
                            + hr.getGuestName());
                }

                iterator.remove();
                System.out.println("Reservation cancelled.");
                return;
            }
        }

        System.out.println("Reservation not found.");
    }
}