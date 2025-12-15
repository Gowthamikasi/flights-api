package com.example.flights.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "flight_table")
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String origin;
    private String destination;

    @Column(name = "flight_number")
    private int flightNumber;
    private double price;

    @Column(name = "departure_time")
    private String departureTime;
}

