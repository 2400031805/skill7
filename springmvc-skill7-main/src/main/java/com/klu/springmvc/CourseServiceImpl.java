package com.klu.springmvc;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    CourseRepository repo;

    public Course addCourse(Course c) {
        return repo.save(c);
    }

    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    public Course getCourse(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Course updateCourse(Long id, Course c) {
        Course ex = repo.findById(id).orElse(null);
        if(ex != null) {
            ex.setTitle(c.getTitle());
            ex.setDuration(c.getDuration());
            ex.setFee(c.getFee());
            return repo.save(ex);
        }
        return null;
    }

    public void deleteCourse(Long id) {
        repo.deleteById(id);
    }
}