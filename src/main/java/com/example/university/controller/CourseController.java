package com.example.university.controller;

import com.example.university.model.Course;
import com.example.university.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/courses")
public class CourseController {

	private final CourseService service;

	public CourseController(CourseService service) {
		this.service = service;
	}

	
	@PostMapping
	public ResponseEntity<Course> addCourse(@RequestBody Course course) {
		Course created = service.addCourse(course);
		return new ResponseEntity<>(created, HttpStatus.CREATED);
	}

	
	@GetMapping
	public ResponseEntity<List<Course>> getAllCourses() {
		List<Course> courses = service.getAllCourses();
		return ResponseEntity.ok(courses);
	}

	
	@GetMapping("/{id}")
	public ResponseEntity<?> getCourseById(@PathVariable Long id) {
	    Optional<Course> optionalCourse = service.getCourseById(id); 

	    if (optionalCourse.isPresent()) {
	        return ResponseEntity.ok(optionalCourse.get()); 
	    } else {
	        return new ResponseEntity<>("Course not found", HttpStatus.NOT_FOUND); 
	    }
	}

	// Update
	@PutMapping("/{id}")
	public ResponseEntity<?> updateCourse(@PathVariable Long id, @RequestBody Course course) {
		Course updated = service.updateCourse(id, course);
		if (updated != null)
			return ResponseEntity.ok(updated);
		return new ResponseEntity<>("Course not found", HttpStatus.NOT_FOUND);
	}

	// Delete
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteCourse(@PathVariable Long id) {
		if (service.deleteCourse(id))
			return ResponseEntity.ok("Course deleted successfully");
		return new ResponseEntity<>("Course not found", HttpStatus.NOT_FOUND);
	}

	// Search by Title
	@GetMapping("/search/{title}")
	public ResponseEntity<List<Course>> searchCourses(@PathVariable String title) {
		List<Course> courses = service.searchCoursesByTitle(title);
		return ResponseEntity.ok(courses);
	}
}