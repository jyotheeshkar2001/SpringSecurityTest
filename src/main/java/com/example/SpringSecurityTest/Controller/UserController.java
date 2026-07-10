package com.example.SpringSecurityTest.Controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringSecurityTest.JWTUtil.JWTUtil;
import com.example.SpringSecurityTest.Model.User;
import com.example.SpringSecurityTest.Model.UserAuth;
import com.example.SpringSecurityTest.Service.UserService;
import com.example.SpringSecurityTest.USERDTO.UserDTO;

@RestController
public class UserController {
	
	@Autowired
	public UserService us;
	
	@Autowired
	public UserDTO dto;
	
	  @Autowired
	    private AuthenticationManager authenticationManager;
	  
	  @Autowired
	  private UserDetailsService service;
	  
	  @Autowired
	  private JWTUtil util;
	
//	@Autowired
//	public UserAuth userAuth;
	
	@GetMapping("/admin/{name}")
	public User getUser(@PathVariable("name") String name) throws SQLException {
		
		System.out.println("user logged in");
		return us.getUser(name);
	}
	
	@GetMapping("/admin/{name}/getRequiredInfo")
	public List<UserDTO> getRequiredInfo(@PathVariable("name") String name) throws SQLException {
		
		
		
		return us.getRequiredInfo(name);
	}
	
	@PostMapping("/login")
	public String generateJWT(@RequestBody UserAuth uath) {
		
		authenticationManager.authenticate
		(new UsernamePasswordAuthenticationToken(uath.getUsername(),uath.getPassword()));
		
		UserDetails details=service.loadUserByUsername(uath.getUsername());
		
		
		
		
		return util.generateToken(details);
		
	}
	
	
	
	
	
	

}
