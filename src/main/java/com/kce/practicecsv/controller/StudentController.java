package com.kce.practicecsv.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kce.practicecsv.model.Student;
import com.kce.practicecsv.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@GetMapping("/load")
	public String loadCSV() throws Exception{
		studentService.loadFromCSV();
		return "csv loaded";
	}
	
	@PostMapping
	public Student addStudent(@RequestBody Student student)
	{
		return studentService.saveStudent(student);
	}
	
	@GetMapping
	public List<Student> getAll()
	{
		return studentService.getAllStudents();
	}
	
	@GetMapping("/dept/{dept}")
	public List<Student> getByDept(@PathVariable String dept)
	{
		return studentService.getByDept(dept);
	}
	
	@GetMapping("/sort/{field}")
	public List<Student> getSorted(@PathVariable String field)
	{
		return studentService.getSorted(field);
	}
	
	

}
