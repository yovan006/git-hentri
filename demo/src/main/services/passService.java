package com.example.buspass.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.buspass.domain.BusPass;
import com.example.buspass.repository.PassRepo;

@Service
public class PassService {

    @Autowired
    private PassRepo repo;

    public void applyPass(BusPass pass) {
        pass.setStatus("Pending");
        repo.save(pass);
    }

    public List<BusPass> getPass(int studentId) {
        return repo.findByStudentId(studentId);
    }
}
