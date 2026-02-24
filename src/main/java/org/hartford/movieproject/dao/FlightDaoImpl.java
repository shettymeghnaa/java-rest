package org.hartford.movieproject.dao;

import org.hartford.movieproject.model.Flight;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
@Component
public class FlightDaoImpl implements FlightDao{
    List<Flight> flights = new ArrayList<>();
    @Override
    public Flight save(Flight flight) {
        flights.add(flight);
        return flight;
    }

    @Override
    public boolean deleteById(int id) {
        Iterator<Flight> it = flights.iterator();
        while (it.hasNext()) {
            Flight f = it.next();
            if (f.getId() == id) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Flight> findAll() {
        return flights;
    }

    @Override
    public Flight findById(int id) {
        Flight fl = new Flight();
        for (Flight f : flights) {
            if (f.getId() == id) {
                fl = f;
            }
        }
        return fl;
    }

    @Override
    public List<Flight> findBySourceAndDestinationAndDepartureDate(String source, String destination, String departureDate) {
        List<Flight> fl = new ArrayList<>();
        for (Flight f : flights) {
            if (f.getSource().equalsIgnoreCase(source) && f.getDestination().equalsIgnoreCase(destination) && f.getDepartureDate().equalsIgnoreCase(departureDate)) {
                fl.add(f);
            }
        }
        return fl;
    }

    @Override
    public List<Flight> sortBySource() {
        return List.of();
    }
}
