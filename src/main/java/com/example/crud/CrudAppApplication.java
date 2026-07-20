package com.example.crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CrudAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(CrudAppApplication.class, args);
        System.out.println("✅ CRUD Application Started Successfully!");
        System.out.println("📝 API: http://localhost:8080/api/students");
        System.out.println("🔍 H2 Console: http://localhost:8080/h2-console");
    }
}