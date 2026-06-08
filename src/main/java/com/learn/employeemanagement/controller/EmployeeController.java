package com.learn.employeemanagement.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.employeemanagement.entity.Employee;
import com.learn.employeemanagement.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping
	public ResponseEntity<Employee> createEmployeeProfile(@Valid @RequestBody Employee newProfile){
		return ResponseEntity.ok(employeeService.addNewEmployee(newProfile));
	}
	
	@GetMapping
	public ResponseEntity<List<Employee>> listAllProfiles(){
		return ResponseEntity.ok(employeeService.getAllEmployees());
		
	}
	
	@GetMapping("/department/{dept}")
	public ResponseEntity<List<Employee>>  filterByDeptName(@PathVariable String dept){
		return ResponseEntity.ok(employeeService.getEmployeeByDept(dept));
	}
	
	@PutMapping("/{id}/salary")
	public ResponseEntity<Employee> patchSalaryAmount(@PathVariable Long id, 
			@RequestBody Map<String, Double> payLoad){
		Double valueInput = payLoad.get("salary");
		if(valueInput == null || valueInput <= 0) {
			throw new IllegalArgumentException("Salary must be positive");
		}
		return ResponseEntity.ok(employeeService.updateEmployeeSalary(id, valueInput));
		
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Map<String, String>> dropProfileReference(@PathVariable Long id){
		employeeService.deleteEmployee(id);
		return ResponseEntity.ok(Map.of("message", "Employee deleted successfully"));
	}
	
	

}
