package com.example.SpringSecurityTest.UserDetailsService;

import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.example.SpringSecurityTest.Model.User;
import com.example.SpringSecurityTest.Repository.UserRepository;


@Component
public class MyUserDetailsService implements UserDetailsService {

	
	@Autowired
	public UserRepository userRepo;
	
//	@Autowired
//	public CustomDetails cd;
	
	User user=new User();
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	
		try {
			 user=userRepo.getUser(username);
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return new CustomDetails(user);
	}

}
