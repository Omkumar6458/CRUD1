package com.example.service;
import java.util.*;
import com.example.dao.StudentDao;
import com.example.factory.StudentDaoFactory;
import com.exmaple.bean.Student;

public class StudentServiceImp implements StudentService {

	@Override
	public String addStudent(Student student) {
		// TODO Auto-generated method stub
		
		StudentDao studentDao = StudentDaoFactory.getStudentDao();
		
		String status = studentDao.add(student);
		
		
		
		
		return status;
	}

	@Override
	public Student searchStudent(String sid) {
		// TODO Auto-generated method stub
		StudentDao studentDao = StudentDaoFactory.getStudentDao();
		Student student = studentDao.search(sid);
		
		return student;
	}

	@Override
	public String updateStudent(Student student) {
		// TODO Auto-generated method stub
		StudentDao studentDao = StudentDaoFactory.getStudentDao();
		String status  = studentDao.update(student);
		
		return status;
	}

	@Override
	public String deleteStudent(String sid) {
		// TODO Auto-generated method stub
		StudentDao studentDao = StudentDaoFactory.getStudentDao();
		String status = studentDao.delete(sid);
		return status;
	}
	
	@Override
    public List<Student> getAllStudents() {
		StudentDao studentDao = StudentDaoFactory.getStudentDao();
        return studentDao.getAllStudents();
    }

}
