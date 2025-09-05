package com.bloodconnect.blood_connect_backend.controller;

import com.bloodconnect.blood_connect_backend.model.Donor;
import com.bloodconnect.blood_connect_backend.repository.DonorRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donors")
@CrossOrigin(origins = "http://localhost:3000")
public class DonorController {

    private final DonorRepository donorRepository;

    public DonorController(DonorRepository donorRepository) {
        this.donorRepository = donorRepository;
    }

    @PostMapping("/register")
    public Donor registerDonor(@Valid @RequestBody Donor donor) {
        return donorRepository.save(donor);
    }

    @GetMapping("/by-bloodgroup")
    public List<Donor> getDonorsByBloodGroup(@RequestParam String bloodGroup) {
        return donorRepository.findByBloodGroup(bloodGroup);
    }
}