package com.gsn.learnspringboot.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gsn.learnspringboot.dto.UserRequestDTO;
import com.gsn.learnspringboot.dto.UserResponseDTO;
import com.gsn.learnspringboot.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {
	
	private final UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	@PostMapping("/create")
	public UserResponseDTO createUser(@Valid @RequestBody UserRequestDTO dto) {
		return userService.createUser(dto);
	}
	
	@GetMapping("/readall")
	public List<UserResponseDTO> readAllUsers() {
		return userService.readAllUsers();
	}
	
	@GetMapping("/read/{id}")
	public UserResponseDTO readUserById(@PathVariable Long id) {
		return userService.readUserById(id);
	}
	
	@PutMapping("/update/{id}")
	public UserResponseDTO updateUser(@Valid @RequestBody UserRequestDTO dto, @PathVariable Long id) {
		return userService.updateUser(dto, id);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteUser(@PathVariable Long id) {
		return userService.deleteUser(id);
	}
	
	
}
