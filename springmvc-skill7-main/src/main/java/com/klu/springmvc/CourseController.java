package com.klu.springmvc;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/app")
public class CourseController {

    @Autowired
    CourseService service;

    @PostMapping("/courses")
    public ResponseEntity<Course> add(@RequestBody Course c){
        return new ResponseEntity<>(service.addCourse(c), HttpStatus.CREATED);
    }

    @GetMapping("/courses")
    public ResponseEntity<List<Course>> getAll(){
        return new ResponseEntity<>(service.getAllCourses(), HttpStatus.OK);
    }

    @GetMapping("/courses/{id}")
    public ResponseEntity<Course> get(@PathVariable Long id){
        return new ResponseEntity<>(service.getCourse(id), HttpStatus.OK);
    }

    @PutMapping("/courses/{id}")
    public ResponseEntity<Course> update(@PathVariable Long id, @RequestBody Course c){
        return new ResponseEntity<>(service.updateCourse(id,c), HttpStatus.OK);
    }

    @DeleteMapping("/courses/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        service.deleteCourse(id);
        return new ResponseEntity<>("Deleted Successfully", HttpStatus.OK);
    }
}