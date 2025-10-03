package com.pavan.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository("accrepo")
public class AccountRespositoryImpl implements AccountRepository {

	
	@Autowired
	JdbcTemplate jt;
	 
	public void save(int id, String name, int balance) {
		
		String sql =" insert into account values (?, ? , ?) ";
		jt.update(sql, id, name, balance);
		
		
	
		
	}

}
