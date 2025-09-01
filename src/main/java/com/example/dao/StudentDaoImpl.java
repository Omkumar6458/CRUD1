package com.example.dao;
import java.util.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.example.dao.*;
import com.example.factory.ConnectionFactory;
import com.exmaple.bean.Student;
public class StudentDaoImpl implements StudentDao{

	@Override
	public String add(Student student) {
		// TODO Auto-generated method stub
		String status ="";
		PreparedStatement preparedStatement1 = null;
		try {
			Connection connection = ConnectionFactory.getConnection();
			
			 preparedStatement1 = connection.prepareStatement("Select * from STUDENT where SID = ?");
			preparedStatement1.setString(1, student.getSid());
			
			
			ResultSet resultSet = preparedStatement1.executeQuery();
			
			if(resultSet.next() == true)
			{
				status ="EXISTED";
			}else {
				preparedStatement1 = connection.prepareStatement("insert into STUDENT values(?,?,?)");
				preparedStatement1.setString(1,student.getSid());
				preparedStatement1.setString(2,student.getSname());
				preparedStatement1.setString(3,student.getSaddr());
				
				int rowCount = preparedStatement1.executeUpdate();
				
				if(rowCount == 1)
				{
					status ="SUCCESS";
					
				}else {
					status ="FAILURE";
				}
			}
			
		} catch(Exception e)
		{
			e.printStackTrace();
			status = "FAILURE";
		}
		return status;
	}

	@Override
	public Student search(String sid) {
		// TODO Auto-generated method stub
		Student student = null;  
		try {
			
			
			Connection connection = ConnectionFactory.getConnection();
			PreparedStatement preparedStatement = connection.prepareStatement("select * from Student where SID =?");
			preparedStatement.setString(1, sid);
			
			ResultSet resultSet = preparedStatement.executeQuery();
			
			if(resultSet.next() == true)
			{
				student = new Student();
				
				student.setSid(resultSet.getString("SID"));
				student.setSname(resultSet.getString("SNAME"));
				student.setSaddr(resultSet.getString("SADDR"));
				
			}
			else {
				student = null;
			}
			
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return student;
	}

	@Override
	public String update(Student student) {
		// TODO Auto-generated method stub
		String status ="";
		try {
			
			Connection connection = ConnectionFactory.getConnection();
			
			PreparedStatement  preparedStatement = connection.prepareStatement("update STUDENT set SNAME =?, SADDR = ? where SID =?");
			
			preparedStatement.setString(1, student.getSname());
			preparedStatement.setString(2, student.getSaddr());
			preparedStatement.setString(3, student.getSid());
			
			int rowCount = preparedStatement.executeUpdate();
			
			if(rowCount ==1)
			{
				status = "SUCCESS";
			}else {
				status ="FAILURE";
			}
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return status;
	}

	@Override
	public String delete(String sid) {
		// TODO Auto-generated method stub
		
		
		
		String status ="";
		try {
			
			Connection connection = ConnectionFactory.getConnection();
			
			PreparedStatement  preparedStatement = connection.prepareStatement("delete from STUDENT where SID =?");
			
			preparedStatement.setString(1, sid);
			
			int rowCount = preparedStatement.executeUpdate();
			
			if(rowCount ==1)
			{
				status = "SUCCESS";
			}else {
				status = "FAILURE";
			}
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return status;
	
	}
	
	
	
	@Override
	public List<Student> getAllStudents() {
	    List<Student> students = new ArrayList<>();
	    try {
	        Connection connection = ConnectionFactory.getConnection();
	        PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM STUDENT");
	        ResultSet rs = preparedStatement.executeQuery();

	        while (rs.next()) {
	            Student student = new Student();
	            student.setSid(rs.getString("SID"));
	            student.setSname(rs.getString("SNAME"));
	            student.setSaddr(rs.getString("SADDR"));
	            students.add(student);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return students;
	}


	
}
