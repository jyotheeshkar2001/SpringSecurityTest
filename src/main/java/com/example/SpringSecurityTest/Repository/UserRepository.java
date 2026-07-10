package com.example.SpringSecurityTest.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.SpringSecurityTest.Model.User;
import com.example.SpringSecurityTest.USERDTO.UserDTO;
import com.example.SpringSecurityTest.UtilConnection.UtilConnection;

@Repository
public class UserRepository {
	
	@Autowired
	public UtilConnection connection;
	
	
	public User getUser(String username) throws SQLException {
		
		
		Connection con=connection.getConnection();
		PreparedStatement ps=con.prepareStatement("Select * from company.Testing where Name=?");
		
		ps.setString(1, username);
		
		ResultSet rs=ps.executeQuery();	
		
		User user=new User();
		while(rs.next()) {
			
			user.setId(rs.getInt("id"));
			user.setName(rs.getString("Name"));
			user.setPassword(rs.getString("password"));
			user.setRole(rs.getString("Role"));
			
		}
		rs.close();
		ps.close();
		con.close();
		
		return user;
	}

	
	
/*
 * to get the only user required info without exposing the Password of the user
 */
	public List<UserDTO> getRequiredInfo(String username) throws SQLException {
		
		Connection con=connection.getConnection();
		
		PreparedStatement ps=con.prepareStatement("select * from company.Testing where Name=?");
		ps.setString(1, username);
		
		ResultSet rs=ps.executeQuery();
		
		List<UserDTO> dt=new ArrayList<>();
		
		while(rs.next()) {
			UserDTO dto=new UserDTO();
		dto.setId(rs.getInt("id"));
		dto.setName(rs.getString("Name"));
		dto.setRole(rs.getString("Role"));
		dt.add(dto);
		}
		
		return dt;
	}
	

}
