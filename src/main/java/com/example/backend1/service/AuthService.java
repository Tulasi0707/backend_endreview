package com.example.backend1.service;

import com.example.backend1.model.User;
import com.example.backend1.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public String login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getPassword() == null || !user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        String role = user.getRole();
        if (role == null || role.isEmpty()) {
            throw new RuntimeException("User role not set");
        }

        return role;
    }

    public User register(User user) {
        if (user.getEmail() == null || user.getEmail().isEmpty()) {
            throw new RuntimeException("Email is required");
        }
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            throw new RuntimeException("Password is required");
        }

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        user.setRole("user");
        return userRepository.save(user);
    }
}