package com.klu.springmvc;

import java.util.List;

public interface CourseService {
    Course addCourse(Course c);
    List<Course> getAllCourses();
    Course getCourse(Long id);
    Course updateCourse(Long id, Course c);
    void deleteCourse(Long id);
}