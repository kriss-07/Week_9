package com.example.week9;

import java.util.LinkedHashMap;
import java.util.Map;

public class RallyRaceResult implements RaceResult {
    private String raceName;
    private String location;
    private Map<Driver, Integer> results;

    private static int totalRaces = 0;

    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
        this.results = new LinkedHashMap<>();
        totalRaces++;
    }

    public String getRaceName() {
        return raceName;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public void recordResult(Driver driver, int position, int points) {
        results.put(driver, points);
        driver.addPoints(points);
    }

    @Override
    public Map<Driver, Integer> getResults() {
        return results;
    }

    public static int getTotalRaces() {
        return totalRaces;
    }

    public String displayResults() {
        StringBuilder sb = new StringBuilder();
        sb.append("Race: ").append(raceName).append(" (").append(location).append(")\n");

        int position = 1;
        for (Map.Entry<Driver, Integer> entry : results.entrySet()) {
            sb.append("Position ")
                    .append(position)
                    .append(": ")
                    .append(entry.getKey().getName())
                    .append(" - ")
                    .append(entry.getValue())
                    .append(" points\n");
            position++;
        }
        return sb.toString();
    }
}
