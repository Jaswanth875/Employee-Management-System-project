package com.sample.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor(staticName="build")
public class UserRequest {
	@NotNull(message = "Name cannot be null")
	private String name;
	@Pattern(regexp = "^\\d{10}$", message = "Invalid mobile number")
	private String mobile;
	@Email
	private String email;
	@Min(18)
	@Max(60)
	private int age;
	@NotBlank
	private String nationality;
	private String gender;
	
	}
	

