package com.example.Course.Registration.System.controller;

import com.example.Course.Registration.System.model.Course;
import com.example.Course.Registration.System.model.CourseRegistry;
import com.example.Course.Registration.System.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = {
        "http://localhost:5500",
        "http://127.0.0.1:5500"
})
@RestController

public class CourseController {
    @Autowired
    CourseService courseService;
    @GetMapping("/courses")
    public List<Course> availcourse(){

        return courseService.availcoures();
    }
    @GetMapping("/courses/enrolled")
    public List<CourseRegistry> enrolledstudent(){

        return courseService.enrolledstudent();
    }
    @PostMapping("/courses/register")
    public String registercourse(@RequestParam("name") String name,
                                 @RequestParam("email_id")String email_id,
                                    @RequestParam("Course_name")String Course_name){
        courseService.registercourse(name,email_id,Course_name);
        return "Congratulation!  "+name+" Enrolled Successfull for  "+Course_name;

    }
}
