package com.ecommerce.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ecommerce.customer.entity.Customer;
import com.ecommerce.customer.repository.CustomerRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	private final CustomerRepository customerRepository;

	public CustomUserDetailsService(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

		Customer customer = customerRepository.findByEmail(email);

		if (customer == null) {
			throw new UsernameNotFoundException("Customer not found with email: " + email);
		}

		return new CustomUserDetails(customer);
	}
}