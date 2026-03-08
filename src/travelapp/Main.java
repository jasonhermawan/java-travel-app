package travelapp;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TravelApp app = new TravelApp();

        while (true) {

            try {
            	// Show menu            	
                System.out.println("\n===== Travel Booking System =====");
                System.out.println("1 Search Flights");
                System.out.println("2 Search Hotels");
                System.out.println("3 Book Flight");
                System.out.println("4 Book Hotel");
                System.out.println("5 View Reservations");
                System.out.println("6 Cancel Reservation");
                System.out.println("7 Exit");

                System.out.print("Choose option: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {

                	// Search flights menu
                    case 1:

                        System.out.print("Origin: ");
                        String origin = scanner.nextLine();

                        System.out.print("Destination: ");
                        String destination = scanner.nextLine();

                        System.out.print("Date (YYYY-MM-DD): ");
                        String date = scanner.nextLine();

                        System.out.print("Passengers: ");
                        int passengers = scanner.nextInt();
                        scanner.nextLine();

                        app.searchFlights(origin, destination, date, passengers);
                        break;

                    // Search hotels menu
                    case 2:

                        System.out.print("Location: ");
                        String location = scanner.nextLine();

                        System.out.print("Check-in date: ");
                        String checkin = scanner.nextLine();

                        System.out.print("Check-out date: ");
                        String checkout = scanner.nextLine();

                        System.out.print("Guests: ");
                        int guests = scanner.nextInt();
                        scanner.nextLine();

                        app.searchHotels(location, checkin, checkout, guests);
                        break;

                    // Book flight menu
                    case 3:

                        System.out.print("Flight number: ");
                        String flightNumber = scanner.nextLine();

                        System.out.print("Passenger name: ");
                        String passengerName = scanner.nextLine();

                        System.out.print("Contact: ");
                        String contact = scanner.nextLine();

                        app.bookFlight(flightNumber, passengerName, contact);
                        break;

                    //Book hotel menu
                    case 4:

                        System.out.print("Hotel ID: ");
                        int hotelId = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Guest name: ");
                        String guestName = scanner.nextLine();

                        app.bookHotel(hotelId, guestName);
                        break;

                    // View reservations menu
                    case 5:
                        app.viewReservations();
                        break;

                    // Cancel reservation menu
                    case 6:

                        System.out.print("Confirmation number: ");
                        int conf = scanner.nextInt();

                        app.cancelReservation(conf);
                        break;

                    // Exit menu
                    case 7:
                        scanner.close();
                        System.out.println("Bye");
                        return;

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (InputMismatchException e) {

                System.out.println("Invalid input. Please enter correct data.");
                scanner.nextLine();

            } catch (Exception e) {

                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }
}