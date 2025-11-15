package com.studentpayment.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.studentpayment.model.Studentpayment;

@Repository
public interface StudentRepository extends JpaRepository<Studentpayment,Long> {

	
}
