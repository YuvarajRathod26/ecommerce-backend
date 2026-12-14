package com.ecommerce.customer.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.customer.dto.CustomerRequestDTO;
import com.ecommerce.customer.dto.CustomerResponseDTO;
import com.ecommerce.customer.service.CustomerService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/customers")
public class CustomerController {

	private final CustomerService cservice;

	public CustomerController(CustomerService cservice) {
		this.cservice = cservice;
	}

	@PostMapping
	public ResponseEntity<CustomerResponseDTO> saveCustomer(@Valid @RequestBody CustomerRequestDTO requestDTO) {
		CustomerResponseDTO response = cservice.saveCustomer(requestDTO);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@GetMapping
	public List<CustomerResponseDTO> findAllCustomers() {
		return cservice.findAllCustomers();
	}

	@PreAuthorize("hasRole('ADMIN') or authentication.principal.customerId == #id")
	@GetMapping("/{id}")
	public CustomerResponseDTO getCustomerById(@PathVariable Long id) {
		return cservice.findCustomerById(id);
	}

	@PreAuthorize("hasRole('ADMIN') or authentication.principal.customerId == #id")
	@DeleteMapping("/{id}")
	public String deleteCustomer(@PathVariable Long id) {

		cservice.deleteCustomer(id);

		return "Customer deleted successfully";

	}

	@PreAuthorize("hasRole('ADMIN') or authentication.principal.customerId == #id")
	@PutMapping("/{id}")
	public CustomerResponseDTO updateCustomer(@PathVariable Long id,
			@Valid @RequestBody CustomerRequestDTO requestDTO) {

		return cservice.updateCustomer(id, requestDTO);
	}

}
