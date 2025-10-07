package com.studentmanagement.repository;

import com.studentmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    
    // Custom query methods (Spring Data JPA will implement automatically)
    List<Student> findByNameContainingIgnoreCase(String name);
    
    List<Student> findByDepartment(String department);
    
    boolean existsByEmail(String email);
}