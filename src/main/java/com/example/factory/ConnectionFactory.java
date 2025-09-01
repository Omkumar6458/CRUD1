package com.example.factory;


import java.sql.*;
public class ConnectionFactory {
 private static Connection connection;
 
 static {
	 try {
		 
		 Class.forName("com.mysql.cj.jdbc.Driver");
		 
		 connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/Studentdb","root","Om@645800");
		 
	 } catch(Exception e)
	 {
		 e.printStackTrace();
	 }
 }
 
 public static Connection getConnection()
 {
	 return connection;
 }
    
 public static void closeConnection()
 {
	 try {
		 connection.close();
		 
	 } catch(Exception e)
	 {
		 e.printStackTrace();
	 }
 }
 
}
