package com.example.week9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ChampionshipManager {
    private static ChampionshipManager instance;

    private List<Driver> drivers;
    private List<RallyRaceResult> races;

    private ChampionshipManager() {
        drivers = new ArrayList<>();
        races = new ArrayList<>();
    }

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
    }

    public void addRaceResult(RallyRaceResult result) {
        races.add(result);
    }

    public List<Driver> getDrivers() {
        return drivers;
    }

    public List<RallyRaceResult> getRaces() {
        return races;
    }

    public static List<Driver> getChampionshipStandings() {
        ChampionshipManager manager = getInstance();
        List<Driver> standings = new ArrayList<>(manager.drivers);

        Collections.sort(standings, new Comparator<Driver>() {
            @Override
            public int compare(Driver d1, Driver d2) {
                return d2.getTotalPoints() - d1.getTotalPoints();
            }
        });

        return standings;
    }

    public static Driver findLeadingDriver() {
        List<Driver> standings = getChampionshipStandings();
        if (standings.isEmpty()) {
            return null;
        }
        return standings.get(0);
    }

    public static int calculateTotalChampionshipPoints() {
        ChampionshipManager manager = getInstance();
        int total = 0;
        for (Driver driver : manager.drivers) {
            total += driver.getTotalPoints();
        }
        return total;
    }
}