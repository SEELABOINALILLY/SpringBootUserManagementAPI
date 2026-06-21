package com.cg.backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	
	static final String url = System.getenv("DB_URL");
	static final String user_name = System.getenv("DB_USERNAME");
	static final String password = System.getenv("DB_PASSWORD");
	
	public static Connection getConnection() throws SQLException
	{
		Connection con=DriverManager.getConnection(url,user_name,password);
		return con;
	}
}
