package com.example.demo;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StudentServiceTest {

    StudentRepository repo = mock(StudentRepository.class);
    StudentService service = new StudentService(repo);

    @Test
    void testSaveStudent() {
        Student s = new Student();
        s.setName("John");

        when(repo.save(s)).thenReturn(s);

        Student result = service.save(s);

        assertEquals("John", result.getName());
        verify(repo).save(s);
    }

    @Test
    void testGetById() {
        Student s = new Student();
        s.setId(1L);
        s.setName("test");

        when(repo.findById(1L)).thenReturn(Optional.of(s));

        Student result = service.getById(1L);

        assertEquals("test1", result.getName());
    }
}