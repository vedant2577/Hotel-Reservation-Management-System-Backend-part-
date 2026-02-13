package com.example.demo.model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="Customer_Booking_Table")
public class CustomerBooking {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long customerBookingId;
	
	@Column(name="First_Name",length = 100,nullable = false)
	private String firstName;
	@Column(name="last_name", length = 100, nullable=false)
	private String lastName;
	@Column(name="email", length = 150, unique = true)
	private String email;
	@Column(name="address", length = 255)
	private String address;
    @Column(name="phone_no", length = 15)
	private String phoneNo;
	@Column(name="aadhar_no", length = 12, unique = true)
	private String aadharNo;
	@Column(name="room_no", length = 5)
	private String roomNo;
	@Column(name="room_type", length = 50)
	private String roomType;
	@Column(name="Check_In")
	private LocalDate checkIn;
	@Column(name="Check_Out")
	private LocalDate checkOut;
	

}
