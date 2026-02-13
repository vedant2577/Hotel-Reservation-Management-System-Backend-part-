package com.example.demo.controller;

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

import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.model.CustomerBooking;
import com.example.demo.service.CustomerService;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/customerBooking")
public class CustomerController {
	
	@Autowired
	private CustomerService customerService;
	
	
	// to get list of Booking
	@GetMapping("/AllBooking")
	public ResponseEntity<List<CustomerBooking>> getAllBooking(){
		List<CustomerBooking> allBooking= customerService.getAllBooking();
		return ResponseEntity.ok(allBooking);
		
	}
	
	// Customer Registration
	@PostMapping("/register")
	public ResponseEntity<CustomerBooking>  customerRegistration(@RequestBody CustomerBooking customerBooking ) {
		customerService.customerRegistration(customerBooking);
		CustomerBooking custBooking=customerService.customerRegistration(customerBooking);
		return ResponseEntity.ok(custBooking);
		
	}
	
	// get customer details by Booking Id
	@GetMapping("/customerId/{customerBookingId}")
	public ResponseEntity<CustomerBooking> getByCustomerBookingId(@PathVariable Long customerBookingId) {
	 CustomerBooking booking=customerService.getByCustomerBookingId(customerBookingId);
		return ResponseEntity.ok(booking);
	}
	
	//get customer details by keyword(firstName or lastName or room no)
	@GetMapping("/keyword/{keyword}")
	public ResponseEntity<List<CustomerBooking>> searchByKeyword(@PathVariable("keyword") String keyword){
		return customerService.searchByKeyword(keyword);
		
	}
	
	// Update customer details
	@PutMapping("/update")
	public ResponseEntity<String> updateDetails(@RequestBody CustomerBooking customerBooking){
		customerService.updateDetails(customerBooking);
		
		return ResponseEntity.ok("Details Updated Successfully ");
		
	}
	
	@DeleteMapping("/delete/{customerBookingId}")
	public ResponseEntity<String>deleteDetails(@PathVariable("customerBookingId") Long customerbookingId){
		customerService.deleteDetails(customerbookingId);
		return ResponseEntity.ok("Customer Booking deleted Successfully");
	}

}
