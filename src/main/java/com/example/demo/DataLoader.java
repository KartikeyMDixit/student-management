package com.example.demo;

import com.example.demo.entity.Course;
import com.example.demo.repository.CourseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final CourseRepository courseRepo;

    public DataLoader(CourseRepository courseRepo) {
        this.courseRepo = courseRepo;
    }

    @Override
    public void run(String... args) {

        if (courseRepo.count() == 0) {

            courseRepo.save(new Course(null, "CSE Engineering", "4 Years"));
            courseRepo.save(new Course(null, "Mech Engineering", "4 Years"));
            courseRepo.save(new Course(null, "Civil Engineering", "4 Years"));
            courseRepo.save(new Course(null, "Electrical Engineering", "4 Years"));
            courseRepo.save(new Course(null, "IT Engineering", "4 Years"));
        }
    }
}