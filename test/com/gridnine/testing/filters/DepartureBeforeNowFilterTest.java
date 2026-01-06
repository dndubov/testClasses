package com.gridnine.testing.filters;

import com.gridnine.testing.FlightBuilder;
import com.gridnine.testing.model.Flight;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class DepartureBeforeNowFilterTest {

    @Test
    void testFilterWithPastDeparture() {
        LocalDateTime past = LocalDateTime.now().minusDays(1);
        LocalDateTime future = LocalDateTime.now().plusDays(1);
        Flight pastFlight = FlightBuilder.createFlight(past, future);

        DepartureBeforeNowFilter filter = new DepartureBeforeNowFilter();
        List<Flight> result = filter.filter(List.of(pastFlight));

        assertTrue(result.isEmpty());
    }

    @Test
    void testFilterWithFutureDeparture() {
        LocalDateTime future1 = LocalDateTime.now().plusDays(1);
        LocalDateTime future2 = LocalDateTime.now().plusDays(2);
        Flight futureFlight = FlightBuilder.createFlight(future1, future2);

        DepartureBeforeNowFilter filter = new DepartureBeforeNowFilter();
        List<Flight> result = filter.filter(List.of(futureFlight));

        assertEquals(1, result.size());
    }

    @Test
    void testFilterWithMixedSegments() {
        LocalDateTime past = LocalDateTime.now().minusHours(1);
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime future = LocalDateTime.now().plusHours(1);

        Flight mixedFlight = FlightBuilder.createFlight(past, now, now, future);

        DepartureBeforeNowFilter filter = new DepartureBeforeNowFilter();
        List<Flight> result = filter.filter(List.of(mixedFlight));

        assertTrue(result.isEmpty());
    }

    @Test
    void testEmptyList() {
        DepartureBeforeNowFilter filter = new DepartureBeforeNowFilter();
        List<Flight> result = filter.filter(List.of());

        assertTrue(result.isEmpty());
    }
}