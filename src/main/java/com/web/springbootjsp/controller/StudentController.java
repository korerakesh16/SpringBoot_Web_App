package com.web.springbootjsp.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.web.springbootjsp.model.Student;
import com.web.springbootjsp.service.StudentService;

@Controller
public class StudentController {

    private final StudentService service;
    
    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("student", new Student());
        return "index";
    }

    @PostMapping("/submit")
    public String save(@ModelAttribute Student student) {
        service.save(student);
        return "redirect:/list";
    }

    @GetMapping("/list")
    public String list(Model model) {
        List<Student> students = service.getAll();
        model.addAttribute("students", students);
        return "list";
    }
}
