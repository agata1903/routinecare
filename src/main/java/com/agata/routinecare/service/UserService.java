package com.agata.routinecare.service;

import com.agata.routinecare.dto.UpdateUserDTO;
import com.agata.routinecare.dto.UserDTO;
import com.agata.routinecare.entity.Medication;
import com.agata.routinecare.entity.User;
import com.agata.routinecare.exception.ResourceNotFoundException;
import com.agata.routinecare.repository.MedicationRepository;
import com.agata.routinecare.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final MedicationRepository medicationRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, MedicationRepository medicationRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.medicationRepository = medicationRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(UserDTO request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    public List<Medication> getByUser(Long userId) {
        return medicationRepository.findByUserId(userId);
    }

    public User updateUser(Long id,UpdateUserDTO requestData) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (requestData.getName() != null) {
            user.setName(requestData.getName());
        }
        if (requestData.getEmail() != null) {
            user.setEmail(requestData.getEmail());
        }
        if (requestData.getPassword() != null) {
            user.setPassword(passwordEncoder.encode(requestData.getPassword()));
        }

        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        userRepository.delete(user);
    }
}