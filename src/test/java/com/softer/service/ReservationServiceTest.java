package com.softer.service;

import com.softer.repository.ReservationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class ReservationServiceTest {
    private ReservationRepository reservationRepository;
    private ReservationService reservationService;

    @BeforeEach
    void setUp() {
        reservationRepository = mock(ReservationRepository.class);
        reservationService = new ReservationService(reservationRepository);
    }

    @Test
    void shouldRejectEmptyFields() {
        String result = reservationService.registerReservation("", "", null);
        assertEquals("Debe ingresar los datos requeridos", result);
        verifyNoInteractions(reservationRepository);
    }

    @Test
    void shouldRejectInvalidRoomNumber() {
        String result = reservationService.registerReservation("456", "Carlos", LocalDate.now().plusDays(1));
        assertEquals("Ingrese una habitación valida", result);
        verifyNoInteractions(reservationRepository);
    }

    @Test
    void shouldRejectInvalidClientName() {
        String result = reservationService.registerReservation("101", "123", LocalDate.now().plusDays(1));
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", result);
        verifyNoInteractions(reservationRepository);
    }

    @Test
    void shouldRejectInvalidReservationDate() {
        String result = reservationService.registerReservation("101", "Carlos", LocalDate.now());
        assertEquals("Debe ingresar una fecha valida", result);
        verifyNoInteractions(reservationRepository);
    }

    @Test
    void shouldRegisterReservationSuccessfully() {
        String result = reservationService.registerReservation("101", "Carlos", LocalDate.now().plusDays(1));
        assertEquals("El registro ha sido exitoso", result);
        verify(reservationRepository, times(1)).save(any());
    }
}
