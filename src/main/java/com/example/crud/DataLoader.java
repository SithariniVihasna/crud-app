package com.example.crud;

import com.example.crud.model.Student;
import com.example.crud.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {
    
    private final StudentRepository studentRepository;
    
    // Explicit constructor
    public DataLoader(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    
    @Override
    public void run(String... args) {
        if (studentRepository.count() == 0) {
            studentRepository.save(new Student("John", "Doe", "john@example.com", "Computer Science", 22));
            studentRepository.save(new Student("Jane", "Smith", "jane@example.com", "Mathematics", 21));
            studentRepository.save(new Student("Bob", "Johnson", "bob@example.com", "Physics", 23));
            System.out.println("✅ Sample data loaded!");
        }
    }
}