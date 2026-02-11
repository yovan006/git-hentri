package com.example.buspass.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.buspass.domain.BusPass;
import com.example.buspass.service.PassService;
import jakarta.servlet.http.HttpSession;

@Controller
public class PassController {

    @Autowired
    private PassService service;

    @GetMapping("/applypass")
    public String applyPage() {
        return "applypass";
    }

    @PostMapping("/applypass")
    public String applyPass(BusPass pass, HttpSession session) {
        int id = (int) session.getAttribute("studentId");
        pass.setStudentId(id);
        service.applyPass(pass);
        return "home";
    }

    @GetMapping("/viewpass")
    public String viewPass(Model model, HttpSession session) {
        int id = (int) session.getAttribute("studentId");
        model.addAttribute("passes", service.getPass(id));
        return "viewpass";
    }
}
