package exo;

import models.Trip;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Partie3 {

    // ===== COMPARATORS =====
    Comparator<Trip> byPrice = (t1, t2) -> Double.compare(t2.price(), t1.price());
    Comparator<Trip> byRating = (t1, t2) -> Double.compare(t2.rating(), t1.rating());

    public List<Trip> top10ExpensiveTrips(List<Trip> trips) {
        return trips.stream()
                .sorted(byPrice)
                .limit(10)
                .collect(Collectors.toList());
    }

    public Optional<Trip> bestTrip(List<Trip> trips) {
        return trips.stream()
                .max(byRating);
    }
}