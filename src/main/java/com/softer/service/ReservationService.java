
package com.softer.service;

import com.softer.model.Reservation;
import com.softer.repository.ReservationRepository;
import java.time.LocalDate;

public class ReservationService {
    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public String registerReservation(String roomNumber, String clientName, LocalDate reservationDate) {
        if (roomNumber == null || clientName == null || reservationDate == null ||
                roomNumber.isBlank() || clientName.isBlank()) {
            return "Debe ingresar los datos requeridos";
        }

        if (!roomNumber.matches("[1-3][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }

        if (!clientName.trim().matches("\\p{L}{4,}")) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        if (!reservationDate.isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }

        reservationRepository.save(new Reservation(roomNumber, clientName, reservationDate));
        return "El registro ha sido exitoso";
    }
}
