package com.example.collegemanagement.service;

import java.util.List;
import com.example.collegemanagement.model.Student;

public interface StudentService {

    List<Student> getAllStudents();

    Student saveStudent(Student student);

    void deleteStudent(Long id);

    Student getStudentById(Long id);
}