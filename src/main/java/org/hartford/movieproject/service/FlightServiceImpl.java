package org.hartford.movieproject.service;

import org.hartford.movieproject.dao.FlightDao;
import org.hartford.movieproject.model.Flight;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class FlightServiceImpl implements FlightService{
    @Autowired
    private FlightDao flightDao;

    @Override
    public Flight save(Flight flight) {
        if(flight==null||flight.getSource().isEmpty()||flight.getSource()==null||flight.getDestination()==null||flight.getDestination().isEmpty()||flight.getDepartureDate().isEmpty()||flight.getDepartureDate()==null||flight.getDepartureTime().isEmpty()) {
            return null;
        }
        return flightDao.save(flight);
    }

    @Override
    public boolean deleteById(int id) {
        return flightDao.deleteById(id);
    }

    @Override
    public List<Flight> findAll() {
        return flightDao.findAll();
    }

    @Override
    public Flight findById(int id) {
        return flightDao.findById(id);
    }

    @Override
    public List<Flight> findBySourceAndDestinationAndDepartureDate(String source, String destination, String departureDate) {
        return flightDao.findBySourceAndDestinationAndDepartureDate(source,destination,departureDate);
    }
}
