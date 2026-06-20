package com.example.leavemanagement.config;

import com.example.leavemanagement.model.Role;
import com.example.leavemanagement.model.User;
import com.example.leavemanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            // Seed Admin User
            User admin = new User();
            admin.setName("Admin User");
            admin.setEmail("admin@example.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ROLE_ADMIN);
            userRepository.save(admin);

            // Seed Employee User
            User employee = new User();
            employee.setName("Employee User");
            employee.setEmail("employee@example.com");
            employee.setPassword(passwordEncoder.encode("employee123"));
            employee.setRole(Role.ROLE_EMPLOYEE);
            userRepository.save(employee);

            System.out.println("Database seeded with default Admin (admin@example.com) and Employee (employee@example.com) accounts.");
        }
    }
}
