package com.upi.service;

import java.util.List;
import java.util.Optional;

import com.upi.entity.CreditCard;

public interface Service {
	
	String createRecord(CreditCard cc);
	String editRecord(String name, CreditCard cc);
	void deleteRecord(Long number);
	Optional<CreditCard> getRecord(Long id);
	String editPartial(String name);
	List<CreditCard> getAllDetails();

}
