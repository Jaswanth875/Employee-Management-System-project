package com.sample.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sample.dto.UserRequest;
import com.sample.entity.User;
import com.sample.exception.UserNotFoundException;
import com.sample.service.UserService;

import jakarta.validation.Valid;

@RestController
public class UserController {
	
	@Autowired
	private UserService service;
	
	
	@GetMapping("/welcome")
	public void website() {
		 System.out.println("Welcome to my website");
		 
	}
	
	
	@PostMapping("/saveuser")
	@PreAuthorize("hasRole('USER')")
	public ResponseEntity<User> saveUser(@RequestBody @Valid UserRequest userRequest ){
		return new ResponseEntity<>(service.saveuser(userRequest), HttpStatus.CREATED);
		}
	@GetMapping("/getallusers")
	@PreAuthorize("hasRole('MANAGER')")
	public ResponseEntity<List<User>> getAll(){
		return ResponseEntity.ok(service.getAllUsers());
	}
	
	@GetMapping("/getoneuser/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<User> getUser(@PathVariable int id) throws UserNotFoundException {
		return ResponseEntity.ok(service.findById(id));
				
	}

}
