package com.bloodconnect.blood_connect_backend.repository;

import com.bloodconnect.blood_connect_backend.model.BloodRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BloodRequestRepository extends JpaRepository<BloodRequest, Long> {
}