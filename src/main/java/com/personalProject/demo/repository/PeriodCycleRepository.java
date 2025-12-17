package com.personalProject.demo.repository;

import com.personalProject.demo.model.PeriodCycle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PeriodCycleRepository extends JpaRepository<PeriodCycle, Long> {
    // We extend JpaRepository so we automatically get CRUD methods like:
    // save(), findById(), findAll(), deleteById(), etc.
}




