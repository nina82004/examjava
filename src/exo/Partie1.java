package exo;

import models.Trip;

import java.time.LocalDate;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Partie1 {

    // ===== LAMBDAS =====
    Predicate<Trip> isLong = t -> t.distanceKm() > 10;
    Predicate<Trip> isExpensive = t -> t.price() > 20;
    Predicate<Trip> isBad = t -> t.rating() < 3;

    Predicate<Trip> isRecent = t -> {
        LocalDate today = LocalDate.now();
        LocalDate tripDate = t.startTime().toLocalDate();
        return tripDate.equals(today) || tripDate.equals(today.minusDays(1));
    };

    public List<Trip> longAndExpensiveTrips(List<Trip> trips) {
        return trips.stream()
                .filter(isLong)
                .filter(isExpensive)
                .collect(Collectors.toList());
    }

    public List<Trip> badTrips(List<Trip> trips) {
        return trips.stream()
                .filter(isBad)
                .collect(Collectors.toList());
    }

    public List<Trip> recentTrips(List<Trip> trips) {
        return trips.stream()
                .filter(isRecent)
                .collect(Collectors.toList());
    }
}