package com.lpu.studentmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentManagementWebApplication {

    /**
     * Entry point of LPU Student Management System
     * Prints startup information for developers
     */
    public static void main(String[] args) {
        SpringApplication.run(StudentManagementWebApplication.class, args);

        // Startup logs
        System.out.println("============================================");
        System.out.println("🎓 LPU Student Management System STARTED");
        System.out.println("🌐 Access URL : http://localhost:8080");
        System.out.println("============================================");
    }
}
