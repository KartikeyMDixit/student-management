package com.example.demo.service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    
    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    
    public Student save(Student s) {
        return repo.save(s);
    }

    
    public List<Student> getAll() {
        return repo.findAll();
    }

    
    public Student getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found: " + id));
    }

    
    public Student update(Long id, Student newData) {
        Student s = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        s.setName(newData.getName());
        s.setCourses(newData.getCourses());

        return repo.save(s);
    }

    
    public void deleteById(Long id) {

        Student student = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        student.getCourses().clear(); // 
        repo.save(student);
        repo.delete(student);
    }

    
    public List<Object[]> joinData() {
        return repo.getStudentCourseData();
    }
}