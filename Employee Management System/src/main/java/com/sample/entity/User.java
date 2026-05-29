package com.sample.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="USER_TBL")
@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "build")
public class User {
	@Id
	@GeneratedValue
	private int userId;
	
	private String name;
	private String mobile;
	private String email;
	private int age;
	private String nationality;
	private String gender;
	
}
