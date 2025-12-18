package com.upi.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.upi.entity.CreditCard;
import com.upi.service.UpiServiceImpl;

@RestController
@RequestMapping("api/v1/upi/card")
//Creating Resource Based Version for Upi
public class UpiController {
	
	@Autowired
	private UpiServiceImpl service;

	@PostMapping
	public String createRecord(@RequestBody CreditCard cc) {
		return  service.createRecord(cc);
	}

	@PutMapping("/{name}")
	public String editRecord(@PathVariable String name, @RequestBody CreditCard cc) {
		return service.editRecord(name, cc);
	}

	@DeleteMapping("/{id}")
	public void deleteRecord(@PathVariable Long id) {
		service.deleteRecord(id);
	}

	@GetMapping("/{id}")
	public Optional<CreditCard> getRecord(@PathVariable Long id) {
		return service.getRecord(id);
	}
//	@PatchMapping("/{name}")
//	public String editPartially(@PathVariable String name) {
//		return service.editPartial(name);
//	}
	
	@GetMapping
	public List<CreditCard> getAll(){
		return service.getAllDetails();
	}

}
