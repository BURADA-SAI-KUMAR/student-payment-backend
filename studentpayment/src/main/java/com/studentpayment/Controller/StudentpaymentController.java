package com.studentpayment.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentpayment.Service.Studentpaymentservice;
import com.studentpayment.model.Studentpayment;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "http://localhost:5173") // React Vite default port
public class StudentpaymentController {

	@Autowired
	private Studentpaymentservice studentpaymentservice;
	
	@GetMapping
	public List<Studentpayment> getAll(){
		return studentpaymentservice.ReadAll();
	}
	
	@GetMapping("/{id}")
	public Studentpayment getOne(@PathVariable long id){
		return studentpaymentservice.Read(id);
	}
	
	@PostMapping
	public ResponseEntity<String> CreateData(@RequestBody Studentpayment student){
		return studentpaymentservice.Create(student);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<String> UpdateData(@PathVariable long id,@RequestBody Studentpayment student){
		return studentpaymentservice.Update(id, student);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> DeleteData(@PathVariable long id){
		return studentpaymentservice.Delete(id);
	}
	
	
}
