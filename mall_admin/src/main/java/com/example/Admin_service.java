package com.example;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
@Service
@Transactional
public class Admin_service {
	@Autowired
	private Admin_repositary repositary;
	
	public List <Admin> listAll(){
		return repositary.findAll();
		
	}
	public Admin get(Integer id) {
return repositary.findById(id).get();
}
	public void save(Admin admin) {
		repositary.save(admin);
		
	}
	public void delete(Integer id) {
		repositary.deleteById(id);
		
	}
}  
