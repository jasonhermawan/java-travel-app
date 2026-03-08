package travelapp;

public final class HotelReservation extends Reservation {

    private Hotel hotel;
    private String guestName;

    public HotelReservation(int confirmationNumber,
                            Hotel hotel,
                            String guestName){

        super(confirmationNumber);
        this.hotel = hotel;
        this.guestName = guestName;
    }

    public String getGuestName(){
        return guestName;
    }

    public void display(){

        System.out.println("\nHotel Reservation");
        System.out.println("Guest: "+guestName);
        System.out.println("Hotel: "+hotel);
        System.out.println("Confirmation #: "+confirmationNumber);
    }
}