package com.example.controller;
import java.util.*;
import java.io.IOException;
import java.io.PrintWriter;

import com.example.factory.StudentServiceFactory;
import com.example.service.StudentService;
import com.exmaple.bean.Student;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class ControllerServlet extends HttpServlet{

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 
		
		String requestURI = request.getRequestURI();
		//System.out.println(requestURI);
		
		StudentService studentService = StudentServiceFactory.getStudentService();
		
		String sid = null;
		String sname = null;
		String saddr = null;
		
		Student student = null;
		String status ="";
		
		RequestDispatcher requestDispatcher = null;
		
		if(requestURI.endsWith("add.do"))
		{
			sid = request.getParameter("sid");
			sname = request.getParameter("sname");
			saddr = request.getParameter("saddr");
			
			
			
			student = new Student();
			student.setSid(sid);
			student.setSname(sname);
			student.setSaddr(saddr);
			
		   status = studentService.addStudent(student);
			if(status.equalsIgnoreCase("SUCCESS"))
			{
				requestDispatcher = request.getRequestDispatcher("Success.html");
				requestDispatcher.forward(request, response);
				
			}
			
			if(status.equalsIgnoreCase("Failure"))
			{
				requestDispatcher = request.getRequestDispatcher("Failure.html");
				requestDispatcher.forward(request, response);
				
			}
			
			
			
			if(status.equalsIgnoreCase("EXISTED"))
			{
				requestDispatcher = request.getRequestDispatcher("existed.html");
				requestDispatcher.forward(request, response);
				
			}
			
			
		}
		
		
		
		if(requestURI.endsWith("search.do"))
		{
			sid = request.getParameter("sid");
			student = studentService.searchStudent(sid);
			
			if(student == null)
			{
				requestDispatcher = request.getRequestDispatcher("notexisted.html");
				requestDispatcher.forward(request, response);
				
				
			}else {
				PrintWriter out = response.getWriter();
				
				out.println("<html>");
				out.println("<body bgcolor='#f0ffff'>");
				
				out.println("<br><br><br><br>");
				
				out.println("<table style ='margin-left: auto; margin-right:auto;'border=\"1\" cellpadding=\"10\" cellspacing=\"1\">");
				
			
				
				
				out.println(" <tr><td> Student ID </td> <td>" + student.getSid() + "</td></tr>");
				
				out.println(" <tr><td> Student Name </td> <td>" + student.getSname() + "</td></tr>");
				
				out.println(" <tr> <td> Student Addr </td> <td>" + student.getSaddr() + "</td> </tr>");
				
				out.println("</table></body></html>");
				
				
			}
			
		}
		
		
		if(requestURI.endsWith("editform.do"))
		{
			sid = request.getParameter("sid");
			student = studentService.searchStudent(sid);
			
			if(student == null)
			{
				requestDispatcher = request.getRequestDispatcher("notexisted.html");
				requestDispatcher.forward(request, response);
				
			}else {
				PrintWriter out = response.getWriter();
				out.println("<html>");
				out.println("<body bgcolor='#f0ffff'>");
				
				out.println("<br><br><br><br>");
				
				out.println("<form method ='post' action='update.do'>");
				
				out.println("<table style ='margin-left: auto; margin-right:auto;'border=\"1\" cellpadding=\"10\" cellspacing=\"1\">");
				
			
				
				
	
				
				out.println(" <tr><td> Student ID </td> <td>" + student.getSid() + 
					    "<input type='hidden' name='sid' value='" + student.getSid() + "'></td></tr>");

			

				   // Student Name (editable)
		        out.println("<tr><td>Student Name</td><td><input type='text' name='sname' value='" + student.getSname() + "'></td></tr>");

		        // Student Address (editable)
		        out.println("<tr><td>Student Address</td><td><input type='text' name='saddr' value='" + student.getSaddr() + "'></td></tr>");
  
                 out.println("<tr><td> <input type ='submit' value ='UPDATE'> </td></tr>");
			}
			
			}
		
		
		if(requestURI.endsWith("update.do")) {
			
			sid = request.getParameter("sid");
			sname = request.getParameter("sname");
			saddr = request.getParameter("saddr");
			student = new Student();
			
			student.setSid(sid);
			student.setSname(sname);
			student.setSaddr(saddr);
			
			status = studentService.updateStudent(student);
			
			if(status.equalsIgnoreCase("SUCCESS"))
			{
				requestDispatcher = request.getRequestDispatcher("Success.html");
				requestDispatcher.forward(request, response);
				
			}
			
			if(status.equalsIgnoreCase("Failure"))
			{
				requestDispatcher = request.getRequestDispatcher("Failure.html");
				requestDispatcher.forward(request, response);
				
			}
			
			
		}
		
		
		
if(requestURI.endsWith("delete.do")) {
			
			sid = request.getParameter("sid");
			student = studentService.searchStudent(sid);
			
			if(student ==null)
			{
				requestDispatcher = request.getRequestDispatcher("notexisted.html");
				requestDispatcher.forward(request, response);
				
			}else {
				  status = studentService.deleteStudent(sid); // call servicelayer
				if(status.equalsIgnoreCase("SUCCESS"))
				{
					requestDispatcher = request.getRequestDispatcher("Success.html");
					requestDispatcher.forward(request, response);
					
				}
				
				if(status.equalsIgnoreCase("Failure"))
				{
					requestDispatcher = request.getRequestDispatcher("Failure.html");
					requestDispatcher.forward(request, response);
					
				}
				
			}
			
}



if (requestURI.endsWith("view.do")) {
    List<Student> students = studentService.getAllStudents();

    PrintWriter out = response.getWriter();
    out.println("<html><body bgcolor='#f0ffff'>");
    out.println("<h2 align='center'>All Students</h2>");
    out.println("<table border='1' align='center' cellpadding='10'>");
    out.println("<tr><th>ID</th><th>Name</th><th>Address</th></tr>");

    for (Student student1 : students) {
        out.println("<tr>");
        out.println("<td>" + student1.getSid() + "</td>");
        out.println("<td>" + student1.getSname() + "</td>");
        out.println("<td>" + student1.getSaddr() + "</td>");
        out.println("</tr>");
    }

    out.println("</table>");
    out.println("</body></html>");
}

		
		
		
		
				
	}
		
		
	}

