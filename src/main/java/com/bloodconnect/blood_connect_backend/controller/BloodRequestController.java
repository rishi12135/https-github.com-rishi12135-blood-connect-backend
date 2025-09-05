package com.bloodconnect.blood_connect_backend.controller;



import com.bloodconnect.blood_connect_backend.model.BloodRequest;
import com.bloodconnect.blood_connect_backend.repository.BloodRequestRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "http://localhost:3000")
public class BloodRequestController {

    private final BloodRequestRepository bloodRequestRepository;

    public BloodRequestController(BloodRequestRepository bloodRequestRepository) {
        this.bloodRequestRepository = bloodRequestRepository;
    }

    @PostMapping("/create")
    public BloodRequest createRequest(@Valid @RequestBody BloodRequest request) {
        return bloodRequestRepository.save(request);
    }

    @GetMapping
    public List<BloodRequest> getAllRequests() {
        return bloodRequestRepository.findAll();
    }
}
