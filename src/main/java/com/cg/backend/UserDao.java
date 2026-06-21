 package com.cg.backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDao {
//	DBUtil util;
//	
//	public UserDao(DBUtil util) {
//		super();
//	}
//	
	public void insertUser(int id,String name,String email) throws SQLException 
	{
		Connection conn=DBUtil.getConnection();
		String query="INSERT INTO USER(ID,NAME,EMAIL) VALUES(?,?,?)";
		PreparedStatement statement=conn.prepareStatement(query);
		statement.setInt(1,id);
		statement.setString(2,name);
		statement.setString(3,email);
		statement.executeUpdate();
		System.out.println("User data has been inserted successfully");
	}
	public void updateUser(int id,String email) throws SQLException
	{
		Connection conn=DBUtil.getConnection();
		String query="UPDATE USER SET NAME=?,EMAIL=? WHERE ID=?";
				PreparedStatement statement=conn.prepareStatement(query);
				statement.setInt(1,id);
				//statement.setString(2,name);
				statement.setString(2,email);
				int rowsUpdated=statement.executeUpdate();
				System.out.println("no of rows updated:"+rowsUpdated);
				System.out.println("user data has been updated");
	}
	public void deleteUSer(int id)throws SQLException
	{
		Connection conn=DBUtil.getConnection();
		String query="delete from user where id=?";
		PreparedStatement statement=conn.prepareStatement(query);
		statement.setInt(1, id);
		int deleted_rows=statement.executeUpdate();
		System.out.println("no of rows deleted:"+deleted_rows);
		System.out.println("User Data has been deleted");	
	}
	public List<User> fetchUser() throws SQLException
	{
		Connection conn=DBUtil.getConnection();
		String query="SELECT * FROM USER";
		PreparedStatement statement=conn.prepareStatement(query);
		ResultSet set = statement.executeQuery();
		   List<User> users = new ArrayList<>();
		while(set.next())
		{
			User user = new User();

	        user.setId(set.getInt("id"));
	        user.setName(set.getString("name"));
	        user.setEmail(set.getString("email"));

	        users.add(user);
		}
		 return users;
	}
}