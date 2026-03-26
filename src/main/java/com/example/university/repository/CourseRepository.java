package com.example.university.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.university.model.Course;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByTitleContainingIgnoreCase(String title);
}