package com.kce.practicecsv.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.kce.practicecsv.model.Student;
import com.kce.practicecsv.repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository studentRepository;
	
	public void loadFromCSV() throws Exception{
		
		BufferedReader br = new BufferedReader(
				new InputStreamReader(
						getClass().getResourceAsStream("/students.csv")));
		
		String line;
		br.readLine();
		
		while((line=br.readLine())!=null)
		{
			String[] data=line.split(",");
			Student student=new Student();
			student.setName(data[0]);
			student.setDept(data[1]);
			student.setMarks(Integer.parseInt(data[2]));
			studentRepository.save(student);
		}
	}
	
	public Student saveStudent(Student student)
	{
		return studentRepository.save(student);
	}
	
	public List<Student> getAllStudents()
	{
		return studentRepository.findAll();
	}
	
	public List<Student> getByDept(String dept)
	{
		return studentRepository.findByDept(dept);
	}
	
	public List<Student> getSorted(String field)
	{
		return studentRepository.findAll(Sort.by(Sort.Direction.DESC,field));
	}
	

}
