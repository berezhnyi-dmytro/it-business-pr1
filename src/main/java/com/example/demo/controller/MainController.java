package com.example.demo.controller;

import com.example.demo.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/students")
public class MainController {
    private List<Student> students = new ArrayList<>();

    @GetMapping
    public String showStudents(Model model) {
        model.addAttribute("students", students);
        return "students";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student";
    }

    @PostMapping("/add")
    public String addStudent(@ModelAttribute Student student) {
        students.removeIf(s -> s.getEmail().equals(student.getEmail())); 
        students.add(student);
        return "redirect:/students";
    }

    @GetMapping("/delete/{email}")
    public String deleteStudent(@PathVariable String email) {
        students.removeIf(s -> s.getEmail().equals(email));
        return "redirect:/students";
    }

    @GetMapping("/edit/{email}")
    public String editStudent(@PathVariable String email, Model model) {
        Student student = students.stream()
                .filter(s -> s.getEmail().equals(email))
                .findFirst()
                .orElse(new Student());
        model.addAttribute("student", student);
        return "add-student";
    }
}