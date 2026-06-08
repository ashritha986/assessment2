package com.learn.employeemanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.employeemanagement.entity.Employee;
import com.learn.employeemanagement.repository.EmployeeRepository;

import jakarta.transaction.Transactional;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	@Transactional
	public Employee addNewEmployee(Employee employee) {
		if(employeeRepository.findByEmail(employee.getEmail()).isPresent()) {
			throw new IllegalArgumentException("Employee already Exists ");
			
		}
		return employeeRepository.save(employee);
	}

	@Override
	public List<Employee> getAllEmployees() {
		
		return employeeRepository.findAll();
	}

	@Override
	public List<Employee> getEmployeeByDept(String department) {
		
		return employeeRepository.findByDepartmentIgnoreCase(department);
	}

	@Override
	public Employee updateEmployeeSalary(Long id, Double salary) {
		 Employee existingEmployee = employeeRepository.findById(id)
				 .orElseThrow(() -> new IllegalArgumentException("Employee with "
						 +id+ " is not available "));
		 existingEmployee.setSalary(salary);
		 
		return employeeRepository.save(existingEmployee);
	}

	@Override
	@Transactional
	public void deleteEmployee(Long id) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("cannot delete"));
		employeeRepository.delete(employee);
		
		

	}

	

}
