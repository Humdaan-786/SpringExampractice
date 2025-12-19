package com.backend;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController
@RequestMapping("/employees")
public class employeeController {

	@Autowired
	private employeeRepositiry repo;
	
	@GetMapping
	public List<Employee> get() {
		return repo.findAll();
	}
	
	@PostMapping
	public Employee insertInDb(@Valid @RequestBody Employee e) {
		return repo.save(e);
		
	}
	
//	@PutMapping("/{id}")
//	public String updateById(@RequestBody Employee e,@PathVariable Long id ) {
//		
//		Employee dbemp = repo.findById(id).orElse(null);
//		
//		if(dbemp!=null) {
//			//getter setter shit
//			dbemp.setLaptop(new Laptop(1L,"Lenovo","l12345"));
//
//			return "laptop updated succesfully";
//		}
//		
//		return "Could not update id not found";
//		
//	}

//	@DeleteMapping("{id}")
//	public String delbyid(@PathVariable Long id) {
//		if(repo.existsById(id)!=null)
//		{}
//		return "Not found to dleete";
//		
//	}
	@DeleteMapping("/{id}")
	public String delbyid(@PathVariable Long id) {
		if(repo.existsById(id))
		{
			repo.deleteById(id);
			return "Deleted successfully";
		}
		return "Not found to dleete";
		
	}
	
}
