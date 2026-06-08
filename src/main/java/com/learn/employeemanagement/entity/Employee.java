package com.learn.employeemanagement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = " name cannot be empty")
	@Column(nullable = false)
	private String name;
	
	@NotBlank(message = "Email address cannot be blank")
	@Email(message = "provide corre t email format")
	@Column(nullable = false, unique = true)
	private String email;
	
	@NotBlank(message = "Department is required")
	@Column(nullable = false)
	private String department;
	
	@NotNull(message ="salary cannot be null or zero")
	@Column(nullable = false)
	private double salary;
	
	

}
