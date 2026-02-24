package org.hartford.movieproject.controller;

import org.hartford.movieproject.model.Flight;
import org.hartford.movieproject.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/flights")
public class FlightController {
    @Autowired
    private FlightService flightService;
    @PostMapping("/add")
    public Flight addFlight(@RequestBody Flight flight){
        return flightService.save(flight);
    }
    @DeleteMapping("/remove/{id}")
    public Boolean removeFlight(@PathVariable int id){
        return flightService.deleteById(id);
    }
    @RequestMapping("/findall")
    public List<Flight> findAll(){
        return flightService.findAll();
    }

    @RequestMapping("/find/{id}")
    public Flight findById(@PathVariable int id){
        return flightService.findById(id);
    }

    @RequestMapping("/find/{source}/{destination}/{departureDate}")
    public List<Flight> findBySourceAndDestinationAndDepartureDate(@PathVariable String source, @PathVariable String destination, @PathVariable String departureDate){
        return flightService.findBySourceAndDestinationAndDepartureDate(source, destination, departureDate);
    }
}
