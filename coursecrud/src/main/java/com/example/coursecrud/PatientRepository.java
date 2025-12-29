package com.example.coursecrud;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    // You can add custom methods like:
    // List<Patient> findByDiseaseName(String diseaseName);
    // List<Patient> findByCurrentStatus(String status);
}