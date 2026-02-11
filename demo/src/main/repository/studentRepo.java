package com.example.buspass.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.buspass.domain.Student;

public interface StudentRepo extends JpaRepository<Student, Integer> {
    Student findByEmail(String email);
}
