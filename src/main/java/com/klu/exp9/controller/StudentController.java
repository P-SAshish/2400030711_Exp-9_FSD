package com.klu.exp9.controller;

import com.klu.exp9.entity.Student;
import com.klu.exp9.exception.InvalidInputException;
import com.klu.exp9.exception.StudentNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/student")
public class StudentController {

    private Map<Long, Student> studentDB = new HashMap<>();

    public StudentController() {
        studentDB.put(1L, new Student(1L, "Ashish", "CSE", "ashish@gmail.com"));
        studentDB.put(2L, new Student(2L, "Ravi", "ECE", "ravi@gmail.com"));
        studentDB.put(3L, new Student(3L, "Priya", "EEE", "priya@gmail.com"));
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {
        if (id <= 0) {
            throw new InvalidInputException("ID must be a positive number. Received: " + id);
        }
        Student student = studentDB.get(id);
        if (student == null) {
            throw new StudentNotFoundException("Student not found with ID: " + id);
        }
        return student;
    }
}