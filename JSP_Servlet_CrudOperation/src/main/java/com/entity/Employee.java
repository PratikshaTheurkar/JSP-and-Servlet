package com.entity;

public class Employee {

	private String Roll_no ;
	private String name;
	private String Pass;
	
	public String getRoll_no() {
		return Roll_no;
	}
	public void setRoll_no(String roll_no) {
		Roll_no = roll_no;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPass() {
		return Pass;
	}
	public void setPass(String pass) {
		Pass = pass;
	}
	@Override
	public String toString() {
		return "Employee [Roll_no=" + Roll_no + ", name=" + name + ", Pass=" + Pass + "]";
	}
	
	
}
