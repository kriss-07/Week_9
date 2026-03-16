package com.example.week9;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView textOutput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textOutput = findViewById(R.id.textOutput);

        String output = runChampionshipSimulation();
        textOutput.setText(output);
    }

    private String runChampionshipSimulation() {
        StringBuilder sb = new StringBuilder();

        ChampionshipManager manager = ChampionshipManager.getInstance();

        RallyCar gravelToyota = new GravelCar("Toyota", "GR Yaris Rally1", 500, 35.5);
        RallyCar asphaltToyota = new AsphaltCar("Toyota", "GR Yaris Rally1", 500, 7.5);

        RallyCar gravelHyundai = new GravelCar("Hyundai", "i20 N Rally1", 490, 34.0);
        RallyCar asphaltHyundai = new AsphaltCar("Hyundai", "i20 N Rally1", 490, 8.0);

        RallyCar gravelFord = new GravelCar("Ford", "Puma Rally1", 480, 36.0);
        RallyCar asphaltFord = new AsphaltCar("Ford", "Puma Rally1", 480, 7.0);

        Driver ogier = new Driver("Sebastien Ogier", "France", gravelToyota);
        Driver rovanpera = new Driver("Kalle Rovanpera", "Finland", gravelToyota);
        Driver tanak = new Driver("Ott Tanak", "Estonia", gravelFord);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", gravelHyundai);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        RallyRaceResult rallyFinland = new RallyRaceResult("Rally Finland", "Jyvaskyla");
        rallyFinland.recordResult(ogier, 1, 25);
        rallyFinland.recordResult(tanak, 2, 18);
        rallyFinland.recordResult(rovanpera, 3, 15);
        rallyFinland.recordResult(neuville, 4, 12);
        manager.addRaceResult(rallyFinland);

        ogier.setCar(asphaltToyota);
        rovanpera.setCar(asphaltToyota);
        tanak.setCar(asphaltFord);
        neuville.setCar(asphaltHyundai);

        RallyRaceResult monteCarlo = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        monteCarlo.recordResult(rovanpera, 1, 25);
        monteCarlo.recordResult(neuville, 2, 18);
        monteCarlo.recordResult(ogier, 3, 15);
        monteCarlo.recordResult(tanak, 4, 12);
        manager.addRaceResult(monteCarlo);

        sb.append("===== CHAMPIONSHIP STANDINGS =====\n");
        List<Driver> standings = ChampionshipManager.getChampionshipStandings();
        for (int i = 0; i < standings.size(); i++) {
            Driver driver = standings.get(i);
            sb.append(i + 1)
                    .append(". ")
                    .append(driver.getName())
                    .append(" (")
                    .append(driver.getCountry())
                    .append("): ")
                    .append(driver.getTotalPoints())
                    .append(" points\n");
        }

        sb.append("\n===== CHAMPIONSHIP LEADER =====\n");
        Driver leader = ChampionshipManager.findLeadingDriver();
        if (leader != null) {
            sb.append(leader.getName())
                    .append(" with ")
                    .append(leader.getTotalPoints())
                    .append(" points\n");
        }

        sb.append("\n===== CHAMPIONSHIP STATISTICS =====\n");
        sb.append("Total Drivers: ").append(Driver.getTotalDrivers()).append("\n");
        sb.append("Total Races: ").append(ChampionshipStatistics.getTotalRacesHeld()).append("\n");
        sb.append("Average Points Per Driver: ")
                .append(String.format(Locale.getDefault(), "%.2f",
                        ChampionshipStatistics.calculateAveragePointsPerDriver(manager.getDrivers())))
                .append("\n");
        sb.append("Most Successful Country: ")
                .append(ChampionshipStatistics.findMostSuccessfulCountry(manager.getDrivers()))
                .append("\n");
        sb.append("Total Championship Points: ")
                .append(ChampionshipManager.calculateTotalChampionshipPoints())
                .append("\n");

        sb.append("\n===== RACE RESULTS =====\n");
        for (RallyRaceResult race : manager.getRaces()) {
            sb.append(race.displayResults()).append("\n");
        }

        sb.append("===== CAR PERFORMANCE RATINGS =====\n");
        sb.append("Gravel Car Performance: ")
                .append(String.format(Locale.getDefault(), "%.1f", gravelToyota.calculatePerformance()))
                .append("\n");
        sb.append("Asphalt Car Performance: ")
                .append(String.format(Locale.getDefault(), "%.1f", asphaltToyota.calculatePerformance()))
                .append("\n");

        return sb.toString();
    }
}