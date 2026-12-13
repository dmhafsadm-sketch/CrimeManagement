package com.crime.crime_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crime.crime_management.model.CrimeArea;

public interface CrimeAreaRepository extends JpaRepository<CrimeArea, Long> {
}