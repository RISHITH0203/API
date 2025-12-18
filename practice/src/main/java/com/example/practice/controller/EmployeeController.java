package com.example.practice.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.practice.entity.Employee;
import com.example.practice.service.EmployeeServiceImpl;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	
	@Autowired
	private EmployeeServiceImpl service;
	
	@PostMapping
	public String createEmployee(@RequestBody Employee em) {
		return service.addEmployee(em);
	}
	@GetMapping("/{id}")
	public Optional<Employee> getEmployee(@PathVariable Long id) {
		return service.getEmployee(id);
	}
	
	@DeleteMapping("/{id}")
	public String deleteEmployee(@PathVariable Long id) {
		
		return service.deleteEmployee(id);
	}
	
	@GetMapping
	public List<Employee> getAll(){
		return service.getAllEmployees();
	}

}
