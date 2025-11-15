package com.studentpayment.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.studentpayment.Repository.StudentRepository;
import com.studentpayment.model.Studentpayment;

@Service
public class Studentpaymentservice {
	@Autowired
	private StudentRepository studentRepository;
	
	//crud
	

	public List<Studentpayment> ReadAll() {
		return studentRepository.findAll();
	}
	
	public Studentpayment Read(long id) {
	    return studentRepository.findById(id).orElse(null); // If not found, return null
	}

	

	public ResponseEntity<String> Create(Studentpayment student){
		
		 studentRepository.save(student);
		 return ResponseEntity.ok("StudentPayment details are uploaded in the database");
	}
	
	//Update
	public ResponseEntity<String> Update(long id,Studentpayment student){
          if(studentRepository.existsById(id)) {
        	  Studentpayment Existstudent=studentRepository.getReferenceById(id);
        	  Existstudent.setName(student.getName());
        	  Existstudent.setPhonenumber(student.getPhonenumber());
        	  Existstudent.setAmount(student.getAmount());
        	  Existstudent.setDate(student.getDate());
        	  studentRepository.save(Existstudent);
        	  
          }
		 return ResponseEntity.ok("Existed StudentPayment details are Updated in the database");
	}
	

	public ResponseEntity<String> Delete(@PathVariable long id) {
      studentRepository.deleteById(id);
		return ResponseEntity.ok("StudentPayment Details sucessfully deleted");
	}
	
	
	

}
