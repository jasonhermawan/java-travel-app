# Travel Booking System (Java Console App)

## UML Class Diagram

```id="uml_diagram"
                 +----------------------+
                 |      Reservation     |
                 |----------------------|
                 | confirmationNumber   |
                 |----------------------|
                 | display()            |
                 +----------▲-----------+
                            |
            +---------------+---------------+
            |                               |
+---------------------------+   +---------------------------+
|     FlightReservation     |   |      HotelReservation     |
|---------------------------|   |---------------------------|
| flight                    |   | hotel                     |
| passengerName             |   | guestName                 |
| contact                   |   |                           |
|---------------------------|   |---------------------------|
| display()                 |   | display()                 |
+------------▲--------------+   +------------▲--------------+
             |                               |
             |                               |
       +-----+-----+                   +-----+-----+
       |   Flight   |                   |   Hotel   |
       |-------------|                  |-----------|
       | flightNumber|                  | hotelId   |
       | origin      |                  | name      |
       | destination |                  | location  |
       | date        |                  | price     |
       | price       |                  |           |
       | seats       |                  |           |
       +-------------+                  +-----------+

                    +----------------------+
                    |       TravelApp      |
                    |----------------------|
                    | flights              |
                    | hotels               |
                    | reservations         |
                    |----------------------|
                    | searchFlights()      |
                    | searchHotels()       |
                    | bookFlight()         |
                    | bookHotel()          |
                    | cancelReservation()  |
                    | viewReservations()   |
                    +----------------------+
```

---

# Feature Demonstrations

## 1. Search Flights

### Example Input

```id="input_flight"
Choose option: 1
Origin: Jakarta
Destination: Bali
Date (YYYY-MM-DD): 2026-07-10
Passengers: 2
```

### Example Output

```id="output_flight"
Available Flights:
GA101 | Jakarta -> Bali | 2026-07-10 | $120 | Seats:20
```

If no flights match the criteria:

```id="output_flight_none"
Available Flights:
(no flights available)
```

---

# 2. Search Hotels

### Example Input

```id="input_hotel"
Choose option: 2
Location: Bali
Check-in date: 2026-07-10
Check-out date: 2026-07-12
Guests: 2
```

### Example Output

```id="output_hotel"
Available Hotels:
1 | Grand Bali | Bali | $80
```

---

# 3. Book Flight

### Example Input

```id="input_book_flight"
Choose option: 3
Flight number: GA101
Passenger name: Jason
Contact: 08123456789
```

### Example Output

```id="output_book_flight"
Flight booked successfully!

Flight Reservation
Passenger: Jason
Contact: 08123456789
Flight: GA101 | Jakarta -> Bali | 2026-07-10 | $120 | Seats:20
Confirmation #: 482913
```

The confirmation number is automatically generated as a **random 6-digit number**.

---

# 4. Book Hotel

### Example Input

```id="input_book_hotel"
Choose option: 4
Hotel ID: 1
Guest name: Jason
```

### Example Output

```id="output_book_hotel"
Hotel booked successfully!

Hotel Reservation
Guest: Jason
Hotel: 1 | Grand Bali | Bali | $80
Confirmation #: 638214
```

---

# 5. View Reservations

### Example Input

```id="input_view_reservation"
Choose option: 5
```

### Example Output

```id="output_view_reservation"
Flight Reservation
Passenger: Jason
Contact: 08123456789
Flight: GA101 | Jakarta -> Bali | 2026-07-10 | $120 | Seats:20
Confirmation #: 482913

Hotel Reservation
Guest: Jason
Hotel: 1 | Grand Bali | Bali | $80
Confirmation #: 638214
```

---

# 6. Cancel Reservation

### Example Input

```id="input_cancel"
Choose option: 6
Confirmation number: 482913
```

### Example Output

```id="output_cancel"
Cancelling flight reservation for Jason
Reservation cancelled.
```

If the confirmation number does not exist:

```id="output_cancel_notfound"
Reservation not found.
```

---

# Program Menu

When the program starts, the following menu is displayed:

```id="menu_program"
===== Travel Booking System =====
1 Search Flights
2 Search Hotels
3 Book Flight
4 Book Hotel
5 View Reservations
6 Cancel Reservation
7 Exit
```
