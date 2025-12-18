package com.upi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.upi.entity.CreditCard;
import com.upi.repository.UpiRepository;

import jakarta.transaction.Transactional;


@org.springframework.stereotype.Service
@Transactional
public class UpiServiceImpl implements Service {
	
	@Autowired
	private UpiRepository upiRepository;
	
	@Override
	public String createRecord(CreditCard cc) {
		// TODO Auto-generated method stub
		upiRepository.save(cc);
		return  "Record Created";
	}

	@Override
	public String editRecord(String name, CreditCard cc) {
		// TODO Auto-generated method 
		CreditCard cd = upiRepository.findByName(name);
		cd.setName(cc.getName());
		upiRepository.saveAndFlush(cd);
		return "Record Edited Successfully";
	}

	@Override
	public void deleteRecord(Long id) {
		// TODO Auto-generated method stub
		upiRepository.deleteById(id);
	}

	@Override
	public Optional<CreditCard> getRecord(Long id) {
		// TODO Auto-generated method stub
		Optional<CreditCard> cc =  upiRepository.findById(id);
		return cc;
	}

	@Override
	public String editPartial(String name) {
		// TODO Auto-generated method stub
		return "Record edited partially using PatchMapping";
	}

	public List<CreditCard> getAllDetails() {
		// TODO Auto-generated method stub
		return upiRepository.findAll();
	}

}
