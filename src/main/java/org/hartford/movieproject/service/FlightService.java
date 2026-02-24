package org.hartford.movieproject.service;

import org.hartford.movieproject.model.Flight;

import java.util.List;

public interface FlightService {
    Flight save(Flight flight);
    boolean deleteById(int id);
    List<Flight> findAll();
    Flight findById(int id);
    List<Flight> findBySourceAndDestinationAndDepartureDate(String source, String destination, String departureDate);
}
