package com.cg.backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	static final String url="jdbc:mysql://localhost:3306/usermanagement";
	static final String user_name="root";
	static final String password="root";
	public static Connection getConnection() throws SQLException
	{
		Connection con=DriverManager.getConnection(url,user_name,password);
		return con;
	}
}
