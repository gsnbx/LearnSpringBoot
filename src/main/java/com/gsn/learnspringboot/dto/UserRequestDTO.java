package com.gsn.learnspringboot.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UserRequestDTO {
	
	@NotNull(message = "name cant be null")
	private String name;
	
	@NotNull(message = "age cant be null")
	@Min(value=18)
	@Max(value=30)
	private int age;
	
	@NotNull(message = "pwd cant be null")
	@Size(min=8,max=16)
	private String password;
	
	//getters and setters
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
}
