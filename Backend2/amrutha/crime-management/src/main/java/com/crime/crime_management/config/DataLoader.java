package com.crime.crime_management.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.crime.crime_management.model.CrimeArea;
import com.crime.crime_management.repository.CrimeAreaRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadSampleData(CrimeAreaRepository repo) {
        return args -> {
            if (repo.count() > 0) {
                return;
            }
            repo.save(new CrimeArea("Whitefield", "East Bengaluru", 286, "+12.4%", "High", 82, 12.9698, 77.7500, "Theft"));
            repo.save(new CrimeArea("Marathahalli", "East Bengaluru", 241, "+6.8%", "High", 76, 12.9591, 77.6974, "Vehicle theft"));
            repo.save(new CrimeArea("Koramangala", "South-East Bengaluru", 218, "+3.1%", "High", 72, 12.9352, 77.6245, "Burglary"));
            repo.save(new CrimeArea("Majestic", "Central Bengaluru", 194, "-4.2%", "High", 69, 12.9767, 77.5713, "Theft"));
            repo.save(new CrimeArea("Indiranagar", "East Bengaluru", 173, "-2.6%", "Moderate", 56, 12.9784, 77.6408, "Assault"));
            repo.save(new CrimeArea("Electronic City", "South Bengaluru", 156, "+1.9%", "Moderate", 49, 12.8452, 77.6602, "Other"));
            repo.save(new CrimeArea("Jayanagar", "South Bengaluru", 132, "-8.1%", "Low", 31, 12.9250, 77.5838, "Theft"));
            repo.save(new CrimeArea("Yelahanka", "North Bengaluru", 108, "-5.3%", "Low", 26, 13.1007, 77.5963, "Other"));
        };
    }
}