package com.studentmanagement.service;

import com.studentmanagement.entity.Student;
import java.util.List;

public interface StudentService {
    
    List<Student> getAllStudents();
    
    Student saveStudent(Student student);
    
    Student getStudentById(Long id);
    
    Student updateStudent(Student student);
    
    void deleteStudentById(Long id);
    
    List<Student> searchStudentsByName(String name);
    
    List<Student> getStudentsByDepartment(String department);
}