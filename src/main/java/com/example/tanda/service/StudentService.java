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

    // CREATE
    public Student save(StudentRequest request) {
        StudentEntity entity = new StudentEntity(
                null,
                request.getNim(),
                request.getFullname(),
                request.getAddress(),
                request.getDob()
        );

        var saved = repo.save(entity);

         boolean exists = repo.existsByFullnameAndDob(request.getFullname(), request.getDob());
        if (exists) {
            throw new RuntimeException("Siswa dengan nama lengkap dan tanggal lahir yang sama sudah ada.");
        }

        return new Student(
                saved.getId(),
                saved.getNim(),
                saved.getFullname(),
                saved.getAddress(),
                saved.getDob()
        );
    }

    // READ ALL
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

    // UPDATE
    public Student update(Long id, StudentRequest request) {
        StudentEntity entity = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        entity.setNim(request.getNim());
        entity.setFullname(request.getFullname());
        entity.setAddress(request.getAddress());
        entity.setDob(request.getDob());

        var updated = repo.save(entity);

        return new Student(
                updated.getId(),
                updated.getNim(),
                updated.getFullname(),
                updated.getAddress(),
                updated.getDob()
        );
    }

    // DELETE
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Student not found");
        }
        repo.deleteById(id);
    }
}
