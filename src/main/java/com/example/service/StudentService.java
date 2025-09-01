package com.example.service;

import java.util.List;

import com.exmaple.bean.*;
public interface StudentService {
  
	public String addStudent(Student student);
	public Student searchStudent(String sid);
	public String updateStudent(Student student);
	public String deleteStudent(String sid);
	public List<Student> getAllStudents();
	
}
