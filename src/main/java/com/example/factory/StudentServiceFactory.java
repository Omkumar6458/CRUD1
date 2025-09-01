package com.example.factory;

import com.example.service.*;
public class StudentServiceFactory {

	private static StudentService studentService = null;
	
	static {
		studentService = new StudentServiceImp();
		
	}
	
	public static StudentService getStudentService()
	{
		return studentService;
		
	}
}
