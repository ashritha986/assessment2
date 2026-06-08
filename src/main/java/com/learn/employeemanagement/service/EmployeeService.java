package com.learn.employeemanagement.service;

import java.util.List;

import com.learn.employeemanagement.entity.Employee;

public interface EmployeeService {
	
	Employee addNewEmployee(Employee employee);
	List<Employee> getAllEmployees();
	List<Employee> getEmployeeByDept(String department);
	Employee updateEmployeeSalary(Long id, Double salary);
	void deleteEmployee(Long id);
	
	

}
