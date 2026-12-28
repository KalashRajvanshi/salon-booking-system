package com.salon_booking.service;

import com.salon_booking.entity.Customer;
import com.salon_booking.repository.CustomerRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerLoginService {

    private CustomerRepository customerRepository;
    private PasswordEncoder passwordEncoder;

    public CustomerLoginService(CustomerRepository customerRepository, PasswordEncoder passwordEncoder) {
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean validateLogin(String identifier, String password) {


        Optional<Customer> optionalCustomer = customerRepository.
                                                findByEmailOrPhoneNumber(identifier, identifier);

        if (optionalCustomer.isPresent()) {

            Customer customer = optionalCustomer.get();

            return passwordEncoder.matches(
                    password,
                    customer.getPassword()
            );
        }

        return false;
    }
}
