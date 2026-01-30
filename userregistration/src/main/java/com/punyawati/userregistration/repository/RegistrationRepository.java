package com.punyawati.userregistration.repository;

import com.punyawati.userregistration.entity.RegisteredUserDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationRepository extends JpaRepository<RegisteredUserDetails,Integer> {
}
