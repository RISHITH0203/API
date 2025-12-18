package com.example.practice.service;

import java.util.Optional;

import com.example.practice.entity.Employee;

public interface EmployeeInterface {
	
	Optional<Employee> getEmployee(Long id);
	String addEmployee(Employee e);
	String deleteEmployee(Long id);

}
