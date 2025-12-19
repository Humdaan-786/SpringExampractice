package com.backend;

import jakarta.persistence.Entity;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.validator.constraints.NotBlank;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="employees")
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	
	@Enumerated()
	private Role role;
	//assosisation begins
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="laptop_id")
	@Valid
	private Laptop laptop;
	
	//@Email 
	@CreationTimestamp
	private LocalDate joindate;
	
	@UpdateTimestamp
	private LocalDateTime updatedon;
	
}
