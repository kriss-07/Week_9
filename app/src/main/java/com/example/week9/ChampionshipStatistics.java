package com.example.week9;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChampionshipStatistics {

    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        if (drivers == null || drivers.isEmpty()) {
            return 0.0;
        }

        int totalPoints = 0;
        for (Driver driver : drivers) {
            totalPoints += driver.getTotalPoints();
        }

        return (double) totalPoints / drivers.size();
    }

    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        if (drivers == null || drivers.isEmpty()) {
            return "N/A";
        }

        Map<String, Integer> countryPoints = new HashMap<>();

        for (Driver driver : drivers) {
            int current = 0;
            if (countryPoints.containsKey(driver.getCountry())) {
                current = countryPoints.get(driver.getCountry());
            }
            countryPoints.put(driver.getCountry(), current + driver.getTotalPoints());
        }

        String bestCountry = "N/A";
        int maxPoints = -1;

        for (Map.Entry<String, Integer> entry : countryPoints.entrySet()) {
            if (entry.getValue() > maxPoints) {
                maxPoints = entry.getValue();
                bestCountry = entry.getKey();
            }
        }

        return bestCountry;
    }

    public static int getTotalRacesHeld() {
        return RallyRaceResult.getTotalRaces();
    }
}