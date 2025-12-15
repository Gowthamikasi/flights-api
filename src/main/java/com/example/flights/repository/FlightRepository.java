package com.example.flights.repository;

import com.example.flights.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {

    List<Flight> findByOriginAndDestination(String origin, String destination);

    Flight findByDepartureTime(String departureTime);

    List<Flight> findByDestination(String destination);
}



