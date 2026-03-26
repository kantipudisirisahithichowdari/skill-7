package com.example.university.service;


import com.example.university.model.Course;
import com.example.university.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public Course addCourse(Course course) {
        return repository.save(course);
    }

    public Course updateCourse(Long id, Course course) {
        Optional<Course> existing = repository.findById(id);
        if (existing.isPresent()) {
            Course c = existing.get();
            c.setTitle(course.getTitle());
            c.setDuration(course.getDuration());
            c.setFee(course.getFee());
            return repository.save(c);
        } else {
            return null;
        }
    }

    public boolean deleteCourse(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Course> getCourseById(Long id) {
        return repository.findById(id);
    }

    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    public List<Course> searchCoursesByTitle(String title) {
        return repository.findByTitleContainingIgnoreCase(title);
    }
}