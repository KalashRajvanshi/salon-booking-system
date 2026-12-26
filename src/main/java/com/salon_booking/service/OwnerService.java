package com.salon_booking.service;

import com.salon_booking.dto.OwnerRegistrationRequest;
import com.salon_booking.entity.Owner;
import com.salon_booking.repository.OwnerRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service

public class OwnerService {

    private final OwnerRepository ownerRepository;
    private final PasswordEncoder passwordEncoder;



    public OwnerService(OwnerRepository ownerRepository, PasswordEncoder passwordEncoder) {
        this.ownerRepository = ownerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void registerOwner(OwnerRegistrationRequest request) {
        if(!request.getPassword().equals(request.getConfirmPassword())){
            throw new IllegalArgumentException("Passwords do not match");
        }

        String saloonName = request.getSaloonName().trim().toLowerCase();
        String email = request.getEmail().trim().toLowerCase();
        String phone = request.getPhone().trim();
        String address = request.getAddress().trim().toLowerCase();


        if(ownerRepository.existsBysalonName(saloonName)){
            throw new IllegalArgumentException("Saloon Name already registered");
        }

        if(ownerRepository.existsByphoneNumber(phone)){
            throw new IllegalArgumentException("Phone Number already registered");
        }

        if(ownerRepository.existsBybusinessEmail(email)){
            throw new IllegalArgumentException("Email already registered");
        }

        if(ownerRepository.existsBysalonAddress(address)){
            throw new IllegalArgumentException("Address already registered");
        }

        Owner owner = new Owner();

        owner.setOwnerName(request.getOwnerName());
        owner.setSalonName(saloonName);
        owner.setBusinessEmail(email);
        owner.setPhoneNumber(phone);
        owner.setSalonAddress(address);
        owner.setSalonCity(request.getCity());
        owner.setOwnerPassword(passwordEncoder.encode(request.getPassword()));

        ownerRepository.save(owner);
    }
}