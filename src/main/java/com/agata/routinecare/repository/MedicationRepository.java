package com.agata.routinecare.repository;

import com.agata.routinecare.entity.Medication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalTime;
import java.util.List;

public interface MedicationRepository extends JpaRepository <Medication, Long> {

    List<Medication> findByUserId(Long userId);
    boolean existsByUserIdAndNameIgnoreCaseAndDosageIgnoreCaseAndScheduledTime(
            Long userId,
            String name,
            String dosage,
            LocalTime scheduledTime
    );
}
