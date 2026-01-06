package com.gridnine.testing.filters;

import com.gridnine.testing.FlightBuilder;
import com.gridnine.testing.model.Flight;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class GroundTimeExceedsFilterTest {

    @Test
    void testSingleSegmentFlight() {
        LocalDateTime departure = LocalDateTime.now().plusHours(1);
        LocalDateTime arrival = LocalDateTime.now().plusHours(3);

        Flight flight = FlightBuilder.createFlight(departure, arrival);

        GroundTimeExceedsFilter filter = new GroundTimeExceedsFilter();
        List<Flight> result = filter.filter(List.of(flight));

        assertEquals(1, result.size());
    }

    @Test
    void testFlightWithAcceptableGroundTime() {
        LocalDateTime base = LocalDateTime.now();

        Flight flight = FlightBuilder.createFlight(
                base.plusHours(1), base.plusHours(2),
                base.plusHours(3), base.plusHours(4)
        );

        GroundTimeExceedsFilter filter = new GroundTimeExceedsFilter();
        List<Flight> result = filter.filter(List.of(flight));

        assertEquals(1, result.size());
    }

    @Test
    void testFlightWithExcessiveGroundTime() {
        LocalDateTime base = LocalDateTime.now();

        Flight flight = FlightBuilder.createFlight(
                base.plusHours(1), base.plusHours(2),
                base.plusHours(5), base.plusHours(6)
        );

        GroundTimeExceedsFilter filter = new GroundTimeExceedsFilter();
        List<Flight> result = filter.filter(List.of(flight));

        assertTrue(result.isEmpty());
    }
}