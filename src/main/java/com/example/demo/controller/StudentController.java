package com.example.demo.controller;

import com.example.demo.entity.Student;
import com.example.demo.entity.Course;
import com.example.demo.service.StudentService;
import com.example.demo.repository.CourseRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    @Autowired
    private CourseRepository courseRepo;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("students", service.getAll());
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("student", new Student());

        model.addAttribute("courses", courseRepo.findAll());

        return "add";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute @Valid Student student,
            BindingResult result,
            @RequestParam Long courseId,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("courses", courseRepo.findAll());
            return "add";
        }

        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        student.setCourses(List.of(course));

        service.save(student);

        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {

        Student s = service.getById(id);

        model.addAttribute("student", s);

        model.addAttribute("courses", courseRepo.findAll());

        return "update";
    }

    @PostMapping("/update")
    public String update(@RequestParam Long id,
            @RequestParam String name,
            @RequestParam Long courseId) {

        Student student = service.getById(id);

        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        student.setName(name);

        student.getCourses().clear();
        student.getCourses().add(course);

        service.save(student);

        return "redirect:/";
    }

    @GetMapping("/details")
    public String details(Model model) {
        model.addAttribute("data", service.joinData());
        return "details";
    }
}