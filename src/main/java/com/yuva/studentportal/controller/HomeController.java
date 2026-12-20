package com.yuva.studentportal.controller;

import com.yuva.studentportal.service.StudentService;
import com.yuva.studentportal.service.CourseService;
import com.yuva.studentportal.service.ResultService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final StudentService studentService;
    private final CourseService courseService;
    private final ResultService resultService;

    public HomeController(StudentService studentService,
                          CourseService courseService,
                          ResultService resultService) {

        this.studentService = studentService;
        this.courseService = courseService;
        this.resultService = resultService;
    }


    // Home page
    @GetMapping("/")
    public String home() {

        return "redirect:/dashboard";
    }


    // Login page
    @GetMapping("/login")
    public String login() {

        return "login";
    }


    // Dashboard page
    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute(
                "totalStudents",
                studentService.getTotalStudents()
        );

        model.addAttribute(
                "totalCourses",
                courseService.getTotalCourses()
        );

        model.addAttribute(
                "totalResults",
                resultService.getTotalResults()
        );

        return "dashboard";
    }

}
