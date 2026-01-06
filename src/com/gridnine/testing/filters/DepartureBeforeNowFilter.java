package com.gridnine.testing.filters;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DepartureBeforeNowFilter implements FlightFilter {

    @Override
    public List<Flight> filter(List<Flight> flights) {
        List<Flight> result = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();

        for (Flight flight : flights) {
            boolean isValid = true;
            List<Segment> segments = flight.getSegments();
            for (Segment segment : segments) {
                if (segment.getDepartureDate().isBefore(now)) {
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
        return "Исключены перелёты с вылетом до текущего момента времени";
    }
}