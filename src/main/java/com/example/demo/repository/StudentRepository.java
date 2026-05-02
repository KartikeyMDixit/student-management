package com.example.demo.repository;

import com.example.demo.entity.Student;
import org.springframework.data.jpa.repository.*;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query("SELECT s.name, c.title FROM Student s LEFT JOIN s.courses c")
    List<Object[]> getStudentCourseData();
}