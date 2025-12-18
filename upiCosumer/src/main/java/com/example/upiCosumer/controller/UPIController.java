package com.example.upiCosumer.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import com.example.upiCosumer.dto.Employee;

@RestController
@RequestMapping("api/v1/upiconsumer")
public class UPIController {

	@GetMapping
	public List<Employee> getAll() {
		RestTemplate rt = new RestTemplate();
		List<Employee> list = rt.getForObject("http://localhost:8080/employee", List.class);
		return list;
	}

	@PostMapping
	public String create(@RequestBody Employee e) {
		RestTemplate rt = new RestTemplate();
		String result = rt.postForObject("http://localhost:8080/employee", e, String.class);
		return result;
	}
	
	@PutMapping("/{id}")
	public String edit(@PathVariable("id") Long id, @RequestBody Employee updated) {
		RestTemplate rt = new RestTemplate();
		rt.put("http://localhost:8080/employee/"+id,updated);
		return "Employee Updated";
	}
	
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		RestTemplate rt = new RestTemplate();
		rt.delete("http://localhost:8080/employee/"+id);
		return "Employee Deleted";
	}

}
