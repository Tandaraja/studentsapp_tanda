package com.example.tanda.Controller;


import com.example.tanda.Domain.Student;
import com.example.tanda.Domain.StudentRequest;
import com.example.tanda.service.StudentService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@CrossOrigin
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public Student createStudent(@RequestBody StudentRequest request) {
        return service.save(request);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return service.findAll();
    }
}
