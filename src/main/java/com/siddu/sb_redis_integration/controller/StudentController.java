package com.siddu.sb_redis_integration.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.siddu.sb_redis_integration.entity.Student;
import com.siddu.sb_redis_integration.repository.StudentRepository;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/students")
public class StudentController {

	
	
	private StudentRepository studentRepository;
	
	
	@GetMapping
	public Iterable<Student> getAllStudents(){
		return studentRepository.findAll();
	}
	
	@PostMapping
	public String addStudent(Student student) {
		
		studentRepository.save(student);
		
		return "student saved";
	}
}
