package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.model.CustomerBooking;
import com.example.demo.repository.CustomerRepository;

@Service
public class CustomerService {
	
	@Autowired
	private CustomerRepository customerRepository;

	public CustomerBooking customerRegistration(CustomerBooking customerBooking) {
		// TODO Auto-generated method stub
		return customerRepository.save(customerBooking);
		
	}

	

	public CustomerBooking getByCustomerBookingId(Long customerBookingId) {
		// TODO Auto-generated method stub
		return  customerRepository.findById(customerBookingId)
		      .orElseThrow(()-> new ResourceNotFoundException
				("Booking Not found for Customer Id "+customerBookingId));
	}



	public CustomerBooking getCustomer(long customerBookingId) {
		// TODO Auto-generated method stub
		return customerRepository.findById(customerBookingId).orElse(new CustomerBooking());
		
	}



	



	public ResponseEntity<List<CustomerBooking>> searchByKeyword(String keyword) {
		// TODO Auto-generated method stub
		List<CustomerBooking> result= customerRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrRoomNoContaining(keyword,keyword,keyword);
		if(result.isEmpty()) {
		throw new ResourceNotFoundException("Customer Doesn't exists");
		}
		return ResponseEntity.ok(result);
	}


	

	public CustomerBooking updateDetails(CustomerBooking customerBooking ) {
		// TODO Auto-generated method stub
		
		return customerRepository.save(customerBooking);
		
	}



	public void deleteDetails(Long customerbookingId) {
		// TODO Auto-generated method stub
		customerRepository.deleteById(customerbookingId);
		
	}



	public List<CustomerBooking> getAllBooking() {
		// TODO Auto-generated method stub
		return customerRepository.findAll();
	}



	

	

}
