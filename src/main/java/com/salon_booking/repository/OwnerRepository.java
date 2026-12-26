package com.salon_booking.repository;

import com.salon_booking.entity.Owner;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OwnerRepository extends JpaRepository<Owner, Long> {

    boolean existsBysalonName(String saloonName);

    boolean existsByphoneNumber(String phoneNumber);

    boolean existsBysalonAddress(String salonAddress);

    boolean existsBybusinessEmail(String businessEmail);

}

