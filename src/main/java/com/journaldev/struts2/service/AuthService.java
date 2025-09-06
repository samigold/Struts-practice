package com.journaldev.struts2.service;

public class AuthService {
	
	public boolean authenticate(String username, String password) {
		return "samuel".equals(username) && "admin".equals(password);
	}
}