package com.crime.crime_management.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crime.crime_management.model.CrimeArea;
import com.crime.crime_management.service.CrimeService;

@RestController
public class CrimeController {

    private final CrimeService service;

    public CrimeController(CrimeService service) {
        this.service = service;
    }

    @GetMapping("/dashboard/summary")
    public Map<String, Object> summary() {
        return service.getSummary();
    }

    @GetMapping("/crime/areas")
    public List<CrimeArea> areas() {
        return service.getAreas();
    }

    @GetMapping("/crime/trends")
    public Map<String, Object> trends() {
        return service.getTrends();
    }

    @GetMapping("/crime/predictions")
    public List<Map<String, Object>> predictions() {
        return service.getPredictions();
    }
}