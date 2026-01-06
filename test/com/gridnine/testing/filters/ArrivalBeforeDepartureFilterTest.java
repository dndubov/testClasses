package com.gridnine.testing.filters;

import com.gridnine.testing.FlightBuilder;
import com.gridnine.testing.model.Flight;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ArrivalBeforeDepartureFilterTest {

    @Test
    void testFilterWithInvalidSegment() {
        LocalDateTime departure = LocalDateTime.now().plusHours(2);
        LocalDateTime arrival = LocalDateTime.now().plusHours(1);

        Flight invalidFlight = FlightBuilder.createFlight(departure, arrival);

        ArrivalBeforeDepartureFilter filter = new ArrivalBeforeDepartureFilter();
        List<Flight> result = filter.filter(List.of(invalidFlight));

        assertTrue(result.isEmpty());
    }

    @Test
    void testFilterWithValidSegment() {
        LocalDateTime departure = LocalDateTime.now().plusHours(1);
        LocalDateTime arrival = LocalDateTime.now().plusHours(3);

        Flight validFlight = FlightBuilder.createFlight(departure, arrival);

        ArrivalBeforeDepartureFilter filter = new ArrivalBeforeDepartureFilter();
        List<Flight> result = filter.filter(List.of(validFlight));

        assertEquals(1, result.size());
    }

    @Test
    void testMultiSegmentFlight() {
        LocalDateTime base = LocalDateTime.now();

        Flight flight = FlightBuilder.createFlight(
                base.plusHours(1), base.plusHours(2),
                base.plusHours(4), base.plusHours(3)
        );

        ArrivalBeforeDepartureFilter filter = new ArrivalBeforeDepartureFilter();
        List<Flight> result = filter.filter(List.of(flight));

        assertTrue(result.isEmpty());
    }
}