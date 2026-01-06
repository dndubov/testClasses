package com.gridnine.testing.filters;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import java.util.ArrayList;
import java.util.List;

public class ArrivalBeforeDepartureFilter implements FlightFilter {

    @Override
    public List<Flight> filter(List<Flight> flights) {
        List<Flight> result = new ArrayList<>();

        for (Flight flight : flights) {
            boolean isValid = true;
            List<Segment> segments = flight.getSegments();
            for (Segment segment : segments) {
                if (segment.getArrivalDate().isBefore(segment.getDepartureDate())) {
                    isValid = false;
                    break;
                }
            }
            if (isValid) {
                result.add(flight);
            }
        }
        return result;
    }

    @Override
    public String getDescription() {
        return "Исключены перелёты с датой прилёта раньше даты вылета";
    }
}