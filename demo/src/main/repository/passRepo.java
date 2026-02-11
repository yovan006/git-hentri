package com.example.buspass.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.buspass.domain.BusPass;

public interface PassRepo extends JpaRepository<BusPass, Integer> {
    List<BusPass> findByStudentId(int studentId);
}
