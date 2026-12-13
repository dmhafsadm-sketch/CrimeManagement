package com.crime.crime_management.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "crime_areas")
public class CrimeArea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String sub;
    private int incidents;

    // "change" is a reserved word in MySQL, so the column has another name,
    // but the JSON field stays "change" because CrimeLink expects that.
    @Column(name = "change_pct")
    @JsonProperty("change")
    private String change;

    private String risk;
    private int score;
    private double lat;
    private double lng;
    private String type;

    public CrimeArea() {
    }

    public CrimeArea(String name, String sub, int incidents, String change,
                     String risk, int score, double lat, double lng, String type) {
        this.name = name;
        this.sub = sub;
        this.incidents = incidents;
        this.change = change;
        this.risk = risk;
        this.score = score;
        this.lat = lat;
        this.lng = lng;
        this.type = type;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSub() { return sub; }
    public void setSub(String sub) { this.sub = sub; }

    public int getIncidents() { return incidents; }
    public void setIncidents(int incidents) { this.incidents = incidents; }

    public String getChange() { return change; }
    public void setChange(String change) { this.change = change; }

    public String getRisk() { return risk; }
    public void setRisk(String risk) { this.risk = risk; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public double getLat() { return lat; }
    public void setLat(double lat) { this.lat = lat; }

    public double getLng() { return lng; }
    public void setLng(double lng) { this.lng = lng; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}