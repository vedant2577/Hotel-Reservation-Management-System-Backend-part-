package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import com.example.demo.model.CustomerBooking;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerBooking, Long>{





	List<CustomerBooking> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrRoomNoContaining(String firstName,String lastName, String roomNo);

	

	

}
