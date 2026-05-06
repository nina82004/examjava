package exo;

import models.Trip;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.function.ToDoubleFunction;

public class Partie2 {

    // ===== LAMBDAS =====
    Function<Trip, String> cityExtractor = Trip::city;
    Function<Trip, String> driverExtractor = Trip::driverId;
    ToDoubleFunction<Trip> priceExtractor = Trip::price;
    ToDoubleFunction<Trip> durationExtractor = Trip::durationMin;

    public Map<String, Long> countByCity(List<Trip> trips) {
        return trips.stream()
                .collect(Collectors.groupingBy(
                        cityExtractor,
                        Collectors.counting()
                ));
    }

    public Map<String, Double> revenueByDriver(List<Trip> trips) {
        return trips.stream()
                .collect(Collectors.groupingBy(
                        driverExtractor,
                        Collectors.summingDouble(priceExtractor)
                ));
    }

    public Map<String, Double> avgDurationByCity(List<Trip> trips) {
        return trips.stream()
                .collect(Collectors.groupingBy(
                        cityExtractor,
                        Collectors.averagingDouble(durationExtractor)
                ));
    }
}