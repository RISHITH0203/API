package com.upi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.upi.entity.CreditCard;

@Repository
public interface UpiRepository extends JpaRepository<CreditCard, Long>{

	@Query(value = "select * from credit_card where name=:name", nativeQuery = true)
	CreditCard findByName(String name);

}
