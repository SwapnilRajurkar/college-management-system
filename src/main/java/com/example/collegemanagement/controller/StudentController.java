package com.example.collegemanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.collegemanagement.model.Student;
import com.example.collegemanagement.service.StudentService;

import jakarta.validation.Valid;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("/")
    public String home(Model model) {

        List<Student> students = service.getAllStudents();

        model.addAttribute("students", students);
        model.addAttribute("student", new Student());

        return "index";
    }

    @PostMapping("/save")
    public String saveStudent(@Valid Student student,
                              BindingResult result,
                              Model model) {

        if (result.hasErrors()) {
            model.addAttribute("students", service.getAllStudents());
            return "index";
        }

        service.saveStudent(student);
        return "redirect:/";
    }
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
        return "redirect:/";
    }
    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model) {

        Student student = service.getStudentById(id);

        model.addAttribute("student", student);
        model.addAttribute("students", service.getAllStudents());

        return "index";
    }
    @GetMapping("/search")
    public String searchStudent(@RequestParam(required = false) String id, Model model) {

        model.addAttribute("student", new Student());

        if (id == null || id.trim().isEmpty()) {
            model.addAttribute("students", service.getAllStudents());
            return "index";
        }

        try {
            Long studentId = Long.parseLong(id);
            Student student = service.getStudentById(studentId);

            if (student != null) {
                model.addAttribute("students", List.of(student));
            } else {
                model.addAttribute("students", List.of());
            }

        } catch (NumberFormatException e) {
            model.addAttribute("students", List.of());
        }

        return "index";
    }
  
}