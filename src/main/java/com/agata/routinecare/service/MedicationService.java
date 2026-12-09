package com.agata.routinecare.service;

import com.agata.routinecare.dto.MedicationDTO;
import com.agata.routinecare.dto.UpdateMedDTO;
import com.agata.routinecare.entity.Medication;
import com.agata.routinecare.entity.User;
import com.agata.routinecare.exception.ResourceNotFoundException;
import com.agata.routinecare.repository.MedicationRepository;
import com.agata.routinecare.repository.UserRepository;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicationService {

    private final MedicationRepository medicationRepository;
    private final UserRepository userRepository;

    public MedicationService(MedicationRepository medicationRepository, UserRepository userRepository) {
        this.medicationRepository = medicationRepository;
        this.userRepository = userRepository;
    }

    public Medication registerMedication(MedicationDTO request, String authentication) {
        User user = userRepository.findByEmail(authentication).orElseThrow(() ->
                new ResourceNotFoundException("User not found"));

        Medication medication = new Medication();
        medication.setName(request.getName());

        medication.setDosage(request.getDosage());
        medication.setScheduledTime(request.getScheduledTime());
        if (medicationRepository.existsByUserIdAndNameIgnoreCaseAndDosageIgnoreCaseAndScheduledTime(
                user.getId(), request.getName(), request.getDosage(), request.getScheduledTime())) {
            throw new DuplicateKeyException("Register already exists!");
        }
        medication.setUser(user);

        return medicationRepository.save(medication);
    }

    public List<Medication> getAllMedications() {
        return medicationRepository.findAll();
    }

    public Medication getMedicationById(Long id) {
        return medicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found"));
    }

    public Medication updateMedication(Long id, UpdateMedDTO update) {
        Medication medication = medicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found"));

        if (update.getName() != null) {
            medication.setName(update.getName());
        }

        if (update.getDosage() != null) {
            medication.setDosage(update.getDosage());
        }

        if (update.getScheduledTime() != null) {
            medication.setScheduledTime(update.getScheduledTime());
        }
        return medicationRepository.save(medication);
    }

    public void removeMedication(Long id) {
        Medication medication = medicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found"));

        medicationRepository.delete(medication);
    }
}