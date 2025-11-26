package com.example.tanda.service;



import com.example.tanda.Domain.Student;
import com.example.tanda.Domain.StudentRequest;
import com.example.tanda.entity.StudentEntity;
import com.example.tanda.repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Student save(StudentRequest request) {
        StudentEntity entity = new StudentEntity(
                null,
                request.getNim(),
                request.getFullname(),
                request.getAddress(),
                request.getDob()
        );

        var saved = repo.save(entity);

        return new Student(
                saved.getId(),
                saved.getNim(),
                saved.getFullname(),
                saved.getAddress(),
                saved.getDob()
        );
    }

    public List<Student> findAll() {
        return repo.findAll().stream()
                .map(s -> new Student(
                        s.getId(),
                        s.getNim(),
                        s.getFullname(),
                        s.getAddress(),
                        s.getDob()
                ))
                .toList();
    }
}
