package com.hostelconnect.service;

import com.hostelconnect.entity.User;
import com.hostelconnect.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public User login(String email, String password, String role) {
        // 1. Strict check if user selects Admin role
        if ("admin".equals(role)) {
            if ("admin@hostel.com".equals(email) && "admin123".equals(password)) {
                User admin = userRepository.findByEmail(email);
                if (admin == null) {
                    admin = new User("admin_1", "Administrator", email, "admin");
                    userRepository.save(admin);
                }
                return admin;
            } else {
                throw new RuntimeException("Invalid credentials for Admin. Please use admin@hostel.com");
            }
        }

        // 2. Global check for admin credentials
        if ("admin@hostel.com".equals(email) && "admin123".equals(password)) {
            User admin = userRepository.findByEmail(email);
            if (admin == null) {
                admin = new User("admin_1", "Administrator", email, "admin");
                userRepository.save(admin);
            }
            return admin;
        }

        // 3. Simulation for Students/Owners
        User user = userRepository.findByEmail(email);
        if (user == null) {
            // Auto-register
            String name = email.split("@")[0];
            String formattedName = name.substring(0, 1).toUpperCase() + name.substring(1);
            String id = ("owner".equals(role) ? "owner_" : "student_") + System.currentTimeMillis();

            user = new User(id, formattedName, email, role);
            userRepository.save(user);
        } else {
            // Check if existing user role matches? The original code doesn't strictly
            // restart role if email matches,
            // but effectively returns the user. We'll return the existing user.
            // Original code: always created new user in simulation if not found in local
            // storage, but storage persisted it.
            // If we found it, we return it.
        }
        return user;
    }
}
