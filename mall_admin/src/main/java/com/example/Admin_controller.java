package com.example;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.beans.factory.annotation.Autowired;
@RestController
public class Admin_controller {
	@Autowired 
	private Admin_service service;
	
	//reterival operation
	@GetMapping("/Admin")
	public List<Admin> list(){
		return service.listAll();
		
	}// retrive by id
	@GetMapping("/Admin/{id}")
	public ResponseEntity <Admin> get(@PathVariable Integer id){
		try {
			Admin admin= service.get(id);
			return new ResponseEntity<Admin>(admin,HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<Admin>(HttpStatus.NOT_FOUND);	 
		}
	}
	
	//create
	@PostMapping("/Admin")
	public void add(@RequestBody Admin admin) {
		service.save(admin);
	}
	
	//update
	@PutMapping("/Admin/{id}")
	public ResponseEntity<?> update( @RequestBody Admin admin,@PathVariable Integer id){
	 try {
		Admin existAdmin = service.get(id);	
		 service.save(admin);
		 return new ResponseEntity <> (HttpStatus.OK);
	 } catch (Exception e) {
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	 }
	}
	// delete
	@DeleteMapping("/Admin/{id}")
	public void delete(@PathVariable Integer id) {
		service.delete(id);
	}

}
