package com.example.demo.demoapi;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class CourseController {

    @RequestMapping("/courses")
    public List<Course> retriveAllCourse(){
        return Arrays.asList(
                new Course(1L,"learn AWS","in28Minutes"),
                new Course(2L,"learn DevOps","In28Minutes"),
                new Course(3L,"learn DevOps","In28Minutes"),
                new Course(4L,"learn DevOps","In28Minutes"),
                new Course(5L,"XD   ","In28Minutes"),
                new Course(5L,"S","In28Minutes")
        );
    }
}
