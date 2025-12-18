package com.example.practice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.practice.entity.Employee;
import com.example.practice.repository.EmployeeRepo;

@Service
public class EmployeeServiceImpl implements EmployeeInterface {
	@Autowired
	private EmployeeRepo repo;

	@Override
	public Optional<Employee> getEmployee(Long id) {
		// TODO Auto-generated method stub
		Optional<Employee> e = repo.findById(id);
		return e;
 	}

	@Override
	public String addEmployee(Employee e) {
		// TODO Auto-generated method stub
		repo.save(e);
		return "employee created successfully";
	}

	@Override
	public String deleteEmployee(Long id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
		return "deleted";
	}

	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
	      return repo.findAll();
	}

}
