package com.gridnine.testing;

import com.gridnine.testing.filters.*;
import com.gridnine.testing.model.Flight;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Получаем тестовый набор перелётов
        List<Flight> flights = FlightBuilder.createFlights();

        System.out.println("=== ИСХОДНЫЙ НАБОР ПЕРЕЛЁТОВ ===");
        printFlights(flights);
        System.out.println();

        // Создаём фильтры
        FlightFilter departureFilter = new DepartureBeforeNowFilter();
        FlightFilter arrivalFilter = new ArrivalBeforeDepartureFilter();
        FlightFilter groundTimeFilter = new GroundTimeExceedsFilter();

        // Применяем фильтры
        System.out.println("=== ФИЛЬТР 1: " + departureFilter.getDescription() + " ===");
        List<Flight> filtered1 = departureFilter.filter(flights);
        printFlights(filtered1);
        System.out.println();

        System.out.println("=== ФИЛЬТР 2: " + arrivalFilter.getDescription() + " ===");
        List<Flight> filtered2 = arrivalFilter.filter(flights);
        printFlights(filtered2);
        System.out.println();

        System.out.println("=== ФИЛЬТР 3: " + groundTimeFilter.getDescription() + " ===");
        List<Flight> filtered3 = groundTimeFilter.filter(flights);
        printFlights(filtered3);
    }

    private static void printFlights(List<Flight> flights) {
        if (flights.isEmpty()) {
            System.out.println("(нет перелётов)");
            return;
        }

        for (int i = 0; i < flights.size(); i++) {
            System.out.println((i + 1) + ". " + flights.get(i));
        }
    }
}