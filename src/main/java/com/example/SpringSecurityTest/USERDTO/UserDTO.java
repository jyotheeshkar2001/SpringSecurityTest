package com.example.SpringSecurityTest.USERDTO;

import org.springframework.stereotype.Component;

@Component
public class UserDTO {

	
	
	private int id;
	private String name;
	private String Role;
	public UserDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public UserDTO(int id, String name, String role) {
		super();
		this.id = id;
		this.name = name;
		Role = role;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getRole() {
		return Role;
	}
	public void setRole(String role) {
		Role = role;
	}
	
	
}
