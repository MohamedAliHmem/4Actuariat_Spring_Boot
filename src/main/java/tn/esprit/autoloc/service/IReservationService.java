package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation addReservation(Reservation reservation);

    Reservation updateReservation(Reservation reservation);

    void deleteReservation(Long idReservation);

    Reservation findReservationById(Long idReservation);

    List<Reservation> findAllReservations();

    // Partie V
    List<Reservation> findByDateDebutAfter(LocalDate date);

    List<Reservation> findByDateFinBefore(LocalDate date);
}
