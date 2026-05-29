package com.sample.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sample.dto.UserRequest;
import com.sample.entity.User;
import com.sample.exception.UserNotFoundException;
import com.sample.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository repository;
	
	public User saveuser(UserRequest userRequest) {
		User user = User.build(0, userRequest.getName(), userRequest.getEmail(), userRequest.getMobile(), userRequest.getAge(), 
				userRequest.getNationality(), userRequest.getGender());
		return repository.save(user);
		
		}
	
	public List<User> getAllUsers(){
		 return   repository.findAll();
		
	}
	
	public User findById(int userId) throws UserNotFoundException {
		User user = repository.findByUserId(userId);
		if(user != null) {
			return user;
			}
		
		else {
			throw new UserNotFoundException("No user exists: " + userId);
		}
		
		
	}
	
	
}


