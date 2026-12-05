package com.softer.model;

import java.time.LocalDate;

public class Reservation {
    private String roomNumber;
    private String clientName;
    private LocalDate reservationDate;

    public Reservation(String roomNumber, String clientName, LocalDate reservationDate) {
        this.roomNumber = roomNumber;
        this.clientName = clientName;
        this.reservationDate = reservationDate;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getClientName() {
        return clientName;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }
}
