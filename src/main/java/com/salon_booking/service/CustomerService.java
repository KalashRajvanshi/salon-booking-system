package com.salon_booking.service;

import com.salon_booking.dto.CustomerRegistrationRequest;
import com.salon_booking.entity.Customer;
import com.salon_booking.repository.CustomerRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomerService(CustomerRepository customerRepository,
                           PasswordEncoder passwordEncoder) {
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void registerCustomer(CustomerRegistrationRequest request) {

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match");
        }

        String email = request.getEmail().trim().toLowerCase();
        String phoneNumber = request.getPhoneNumber().trim();

        if (customerRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already registered");
        }

        if (customerRepository.existsByPhoneNumber(phoneNumber)) {
            throw new IllegalArgumentException("Phone number already registered");
        }

        Customer customer = new Customer();

        customer.setFullName(request.getFullName().trim());
        customer.setEmail(email);
        customer.setPhoneNumber(phoneNumber);

        // Save a password hash, never the original password
        customer.setPassword(passwordEncoder.encode(request.getPassword()));

        customerRepository.save(customer);
    }
}