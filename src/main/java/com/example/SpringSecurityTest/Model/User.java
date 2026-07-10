package com.example.SpringSecurityTest.Model;



public class User {
	
	private int id;
	private String Name;
	private String password;
	private String Role;
	
	
	public String getRole() {
		return Role;
	}

	public void setRole(String role) {
		Role = role;
	}

	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

	public User(int id, String name, String password, String role) {
		super();
		this.id = id;
		Name = name;
		this.password = password;
		Role = role;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", Name=" + Name + ", password=" + password + ", Role=" + Role + "]";
	}
	
	
	

}
