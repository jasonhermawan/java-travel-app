package travelapp;

public class Hotel {

    private int hotelId;
    private String name;
    private String location;
    private double price;

    public Hotel(int hotelId,String name,String location,double price){

        this.hotelId = hotelId;
        this.name = name;
        this.location = location;
        this.price = price;
    }

    public int getHotelId(){ return hotelId; }
    public String getLocation(){ return location; }

    public String toString(){

        return hotelId+" | "+name+" | "+location+" | $"+price;
    }
}