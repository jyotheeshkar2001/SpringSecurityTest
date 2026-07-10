package com.example.SpringSecurityTest.Service;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SpringSecurityTest.Model.User;
import com.example.SpringSecurityTest.Repository.UserRepository;
import com.example.SpringSecurityTest.USERDTO.UserDTO;
import com.example.SpringSecurityTest.UserDetailsService.MyUserDetailsService;

@Service
public class UserService {
	
	@Autowired
	public UserRepository ur;
	
	public User getUser(String username) throws SQLException {
		
		return ur.getUser(username);
	}
	
	public List<UserDTO> getRequiredInfo(String username) throws SQLException{
		
		
		return ur.getRequiredInfo(username);
	}

}
