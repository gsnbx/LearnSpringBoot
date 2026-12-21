package com.gsn.learnspringboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gsn.learnspringboot.dto.UserRequestDTO;
import com.gsn.learnspringboot.dto.UserResponseDTO;
import com.gsn.learnspringboot.entity.User;
import com.gsn.learnspringboot.repository.UserRepository;

@Service
public class UserService {
	
	private final UserRepository userRepo;
	
	public UserService(UserRepository userRepository) {
		this.userRepo = userRepository;
	}
	
	//create user
	public UserResponseDTO createUser(UserRequestDTO dto) {
		User user = new User();
		user.setName(dto.getName());
		user.setAge(dto.getAge());
		user.setPassword(dto.getPassword());
		
		User savedUser = userRepo.save(user);
		UserResponseDTO response = new UserResponseDTO();
		
		response.setId(savedUser.getId());
		response.setName(savedUser.getName());
		response.setAge(savedUser.getAge());
		return response;
	}
	
	//read all users
	public List<UserResponseDTO> readAllUsers() {
		List<User> list = userRepo.findAll();
		
		return list.stream().map(user -> {
				UserResponseDTO dto = new UserResponseDTO();
				dto.setId(user.getId());
				dto.setName(user.getName());
				dto.setAge(user.getAge());
				return dto;	
			}).toList();
	}
	
	//read user
	public UserResponseDTO readUserById(Long id) {
		User user = userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found with this id"));
		
		UserResponseDTO dto = new UserResponseDTO();
		dto.setId(user.getId());
		dto.setName(user.getName());
		dto.setAge(user.getAge());
		return dto;
	}
	
	//update user
	public UserResponseDTO updateUser(UserRequestDTO dto, Long id) {
		User user = userRepo.findById(id).orElseThrow(()-> new RuntimeException("User not found with this id"));
		user.setName(user.getName());
		user.setAge(user.getAge());
		user.setPassword(user.getPassword());
		User toUser = userRepo.save(user);
		
		UserResponseDTO response = new UserResponseDTO();
		response.setId(toUser.getId());
		response.setAge(toUser.getAge());
		response.setName(toUser.getName());
		return response;
	}
	
	//delete user
	public String deleteUser(Long id) {
		User user = userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found with this id"));
	
		userRepo.delete(user);
		return "Deleted";	
	}
	
	
}
