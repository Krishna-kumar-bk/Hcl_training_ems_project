package com.example.backend.config;

import com.example.backend.entity.Department;
import com.example.backend.entity.Role;
import com.example.backend.entity.User;
import com.example.backend.repository.DepartmentRepo;
import com.example.backend.repository.userRepo;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final userRepo userRepository;
    private final DepartmentRepo departmentRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(
            userRepo userRepository,
            DepartmentRepo departmentRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("12345678"));
            admin.setRole(Role.ADMIN);
            userRepository.save(admin);
        }

        if (departmentRepository.count() == 0) {
            List<String> names = List.of(
                    "Software Engineering",
                    "Quality Assurance",
                    "DevOps",
                    "Data Science",
                    "UI/UX Design",
                    "IT Support",
                    "Human Resources"
            );
            for (String name : names) {
                Department dept = new Department();
                dept.setDepartmentName(name);
                departmentRepository.save(dept);
            }
        }
    }
}