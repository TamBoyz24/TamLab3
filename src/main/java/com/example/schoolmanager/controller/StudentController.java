package com.example.schoolmanager.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.schoolmanager.model.Student;
import com.example.schoolmanager.service.StudentService;

@Controller
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // Home / list
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("students", service.getAll());
        return "index";           // → templates/index.html
    }

    // Dedicated students page with form
    @GetMapping("/students")
    public String students(Model model) {
        model.addAttribute("students", service.getAll());
        model.addAttribute("student", new Student());   // important for th:object
        return "students";        // → templates/students.html
    }

    @PostMapping("/add")
    public String add(Student student) {
        service.create(student);
        return "redirect:/students";   // or redirect:/ if you prefer home
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/students";   // or redirect:/ 
    }
}