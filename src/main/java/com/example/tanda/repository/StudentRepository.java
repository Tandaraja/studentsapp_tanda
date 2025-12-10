package com.example.tanda.repository;



import com.example.tanda.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
    boolean existsByFullnameAndDob(String fullname, String dob);
}