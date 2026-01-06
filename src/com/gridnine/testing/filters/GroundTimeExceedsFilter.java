package com.gridnine.testing.filters;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class GroundTimeExceedsFilter implements FlightFilter {
    private static final long MAX_GROUND_TIME_HOURS = 2;

    @Override
    public List<Flight> filter(List<Flight> flights) {
        List<Flight> result = new ArrayList<>();

        for (Flight flight : flights) {
            if (!hasExcessiveGroundTime(flight)) {
                result.add(flight);
            }
        }
        return result;
    }

    private boolean hasExcessiveGroundTime(Flight flight) {
        List<Segment> segments = flight.getSegments();
        if (segments.size() <= 1) {
            return false; // у перелёта с одним сегментом нет времени на земле
        }

        long totalGroundTime = 0;
        for (int i = 0; i < segments.size() - 1; i++) {
            LocalDateTime currentArrival = segments.get(i).getArrivalDate();
            LocalDateTime nextDeparture = segments.get(i + 1).getDepartureDate();

            if (nextDeparture.isAfter(currentArrival)) {
                Duration groundTime = Duration.between(currentArrival, nextDeparture);
                totalGroundTime += groundTime.toHours();
            }

            if (totalGroundTime > MAX_GROUND_TIME_HOURS) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String getDescription() {
        return "Исключены перелёты, где общее время на земле превышает 2 часа";
    }
}
