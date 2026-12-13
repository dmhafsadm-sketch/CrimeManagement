package com.crime.crime_management.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.crime.crime_management.model.CrimeArea;
import com.crime.crime_management.repository.CrimeAreaRepository;

@Service
public class CrimeService {

    private final CrimeAreaRepository repo;

    public CrimeService(CrimeAreaRepository repo) {
        this.repo = repo;
    }

    public List<CrimeArea> getAreas() {
        return repo.findAll();
    }

    public Map<String, Object> getSummary() {
        List<CrimeArea> areas = repo.findAll();
        int total = areas.stream().mapToInt(CrimeArea::getIncidents).sum();
        long highRisk = areas.stream()
                .filter(a -> "High".equalsIgnoreCase(a.getRisk()))
                .count();
        double avgScore = areas.stream().mapToInt(CrimeArea::getScore).average().orElse(0);

        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("totalIncidents", total);
        summary.put("highRiskAreas", highRisk);
        summary.put("averageScore", Math.round(avgScore));
        summary.put("predictedCityRisk", levelFor(avgScore));
        return summary;
    }

    // Sample monthly figures (no monthly data is stored yet)
    public Map<String, Object> getTrends() {
        Map<String, Object> trends = new LinkedHashMap<>();
        trends.put("months", List.of("Jul", "Aug", "Sep", "Oct", "Nov", "Dec"));
        trends.put("incidents", List.of(312, 348, 331, 389, 402, 426));
        return trends;
    }

    // Rule-based estimate, not machine learning:
    // current score adjusted by half of the recent % change
    public List<Map<String, Object>> getPredictions() {
        List<Map<String, Object>> result = new ArrayList<>();
        for (CrimeArea a : repo.findAll()) {
            double change = parseChange(a.getChange());
            int predicted = (int) Math.max(0, Math.min(100, Math.round(a.getScore() + change * 0.5)));

            Map<String, Object> p = new LinkedHashMap<>();
            p.put("area", a.getName());
            p.put("level", levelFor(predicted));
            p.put("score", predicted);
            p.put("note", "Rule-based estimate from sample data: current score adjusted by recent change.");
            result.add(p);
        }
        result.sort((x, y) -> Integer.compare((Integer) y.get("score"), (Integer) x.get("score")));
        return result;
    }

    private double parseChange(String change) {
        try {
            return Double.parseDouble(change.replace("%", "").replace("+", "").trim());
        } catch (Exception e) {
            return 0;
        }
    }

    private String levelFor(double score) {
        if (score >= 65) return "High";
        if (score >= 40) return "Moderate";
        return "Low";
    }
}