package com.yuva.studentportal.controller;

import com.yuva.studentportal.entity.Student;
import com.yuva.studentportal.service.StudentService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Display all students and search students
    @GetMapping
    public String listStudents(
            @RequestParam(required = false, defaultValue = "") String keyword,
            Model model) {

        if (keyword.trim().isEmpty()) {
            model.addAttribute("students", studentService.getAllStudents());
        } else {
            model.addAttribute("students", studentService.searchStudents(keyword));
        }

        model.addAttribute("keyword", keyword);

        return "students/student-list";
    }

    // Display add student form
    @GetMapping("/add")
    public String addStudentForm(Model model) {

        model.addAttribute("student", new Student());

        return "students/student-form";
    }

    // Save new student or update existing student
    @PostMapping("/save")
    public String saveStudent(
            @ModelAttribute("student") Student student,
            RedirectAttributes redirectAttributes) {

        try {
            boolean isNewStudent = student.getId() == null;

            studentService.saveStudent(student);

            if (isNewStudent) {
                redirectAttributes.addFlashAttribute(
                        "successMessage",
                        "Student added successfully!"
                );
            } else {
                redirectAttributes.addFlashAttribute(
                        "successMessage",
                        "Student updated successfully!"
                );
            }

            return "redirect:/students";

        } catch (IllegalArgumentException exception) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    exception.getMessage()
            );

            if (student.getId() == null) {
                return "redirect:/students/add";
            } else {
                return "redirect:/students/edit/" + student.getId();
            }
        }
    }

    // Display edit student form
    @GetMapping("/edit/{id}")
    public String editStudent(
            @PathVariable Long id,
            Model model) {

        Student student = studentService.getStudentById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Student not found!")
                );

        model.addAttribute("student", student);

        return "students/student-form";
    }

    // Delete student
    @PostMapping("/delete/{id}")
    public String deleteStudent(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            studentService.deleteStudent(id);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Student deleted successfully!"
            );

        } catch (IllegalArgumentException exception) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    exception.getMessage()
            );
        }

        return "redirect:/students";
    }
}
