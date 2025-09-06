package com.journaldev.struts2.action;

import com.opensymphony.xwork2.ActionSupport;
import com.journaldev.struts2.service.AuthService;


public class LoginAction extends ActionSupport {
	private String name;
	private String pwd;
	
	//dependency: service instance
	
	private AuthService authService = new AuthService();
	
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	
	public String getPwd() { return pwd; }
	public void setPwd(String pwd) { this.pwd = pwd; }
	
	@Override
	
	public String execute() {
		if (authService.authenticate(name, pwd)) {
			return "SUCCESS";
		} else {
			addActionError("Invalid username or password");
			return "ERROR";
		}
	}
	
	
	public void validate() {
		if (name == null || name.trim().isEmpty()) {
			addFieldError("name", "Name is required");
		}
		if (pwd == null || pwd.trim().isEmpty()) {
			addFieldError("pwd", "Password is required");
		}
	}
}

















//public class LoginAction implements Action {
//	
//	@Override
//	public String execute() throws Exception {
//		if("samuel".equals(getName()) && "admin".equals(getPwd()))
//			return "SUCCESS";
//		else return "ERROR";
//	}
//	
//	//Java Bean to hold the form parameters
//	private String name;
//	private String pwd;
//	public String getName() {
//		return name;
//	}
//	
//	public void setName(String name) {
//		this.name = name;
//	}
//	
//	public String getPwd() {
//		return pwd;
//	}
//	
//	public void setPwd(String pwd) {
//		this.pwd = pwd;
//	}
//}