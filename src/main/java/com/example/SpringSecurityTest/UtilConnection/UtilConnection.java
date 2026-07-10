package com.example.SpringSecurityTest.UtilConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.stereotype.Component;


@Component
public class UtilConnection {

	
	
	static String url="jdbc:mysql://localhost:3306/company";
	static String username="root";
	static String password="root";
	
	
	public static Connection getConnection() throws SQLException
	{
		Connection con=DriverManager.getConnection(url, username, password);
		
		return con;
	}
}
