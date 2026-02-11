package com.example.buspass.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.buspass.domain.Student;
import com.example.buspass.repository.StudentRepo;

@Service
public class StudentService {

    @Autowired
    private StudentRepo repo;

    public void register(Student s) {
        repo.save(s);
    }

    public Student login(String email) {
        return repo.findByEmail(email);
    }
}
