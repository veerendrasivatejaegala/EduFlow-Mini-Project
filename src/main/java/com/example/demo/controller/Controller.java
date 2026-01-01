package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Courses;
import com.example.demo.Repository.CoursesRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "http://localhost:3000")
public class Controller {
	@Autowired
	private CoursesRepository repo;
	@GetMapping("/")
	public String login() {
		return "Welcome to this Page";
	}
	@PostMapping("/add")
	public Courses AddCourse(@Valid @RequestBody Courses course) {
		return repo.save(course);
		
	}
	@GetMapping("/getCourses")
	public List<Courses> showAllCourses(){
		return repo.findAll();
	}
	// UPDATE: Modify an existing course
    @PutMapping("/update/{id}")
    public Courses updateCourse(@PathVariable int id, @Valid @RequestBody Courses courseDetails) {
        Courses existingCourse = repo.findById(id)
            .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
        
        existingCourse.setTitle(courseDetails.getTitle());
        existingCourse.setDescription(courseDetails.getDescription());
        existingCourse.setCategory(courseDetails.getCategory());
        
        return repo.save(existingCourse);
    }

    // DELETE: Remove a course
    @DeleteMapping("/delete/{id}")
    public String deleteCourse(@PathVariable int id) {
        repo.deleteById(id);
        return "Course with ID " + id + " has been deleted successfully.";
    }

}
