package org.pranjal.flightapp.service;

import org.pranjal.flightapp.entity.Flight;

import java.util.List;

public interface FlightService {

    Flight save(Flight flight);

    Flight findByCode(long id);

    List<Flight> findByCarrier(String carrier);

    List<Flight> findByRoute(String source, String destination);

    List<Flight> findByPriceRange(double min, double max);

    List<Flight> findAll();

    void deleteByCode(long id);
}
