package com.studentmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentManagementApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(StudentManagementApplication.class, args);
        System.out.println("Student Management System is running...");
        System.out.println("Access the application at: http://localhost:8080");
        System.out.println("REST API available at: http://localhost:8080/api/students");
    }
}