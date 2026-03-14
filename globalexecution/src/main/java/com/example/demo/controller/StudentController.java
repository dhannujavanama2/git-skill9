package com.example.demo.controller;



import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.exception.StudentNotFoundException;
import com.example.demo.model.Student;

@RestController
@RequestMapping("/student")

public class StudentController {
	List<Student>students = List.of(
			new Student(1, "Srii","CSE"),
			new Student(2, "Varshinii","ECE")
			);
	@GetMapping("/{id}")
	public Student getStudent(@PathVariable int id)
	{
		return students.stream()
				 .filter(s -> s.getId() == id)
	                .findFirst()
	                .orElseThrow(() ->
	                        new StudentNotFoundException("Student with ID " + id + " not found"));
	}

}