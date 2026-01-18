package com.bloodlink.bloodlink.controller;


import com.bloodlink.bloodlink.entity.Donor;
import com.bloodlink.bloodlink.service.DonorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donors")
@CrossOrigin
public class DonorController {
    @Autowired
    private final DonorService service;

    public DonorController(DonorService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public Donor register(@RequestBody Donor donor) {
        return service.save(donor);
    }

    @GetMapping("/get")
    public List<Donor> search(
            @RequestParam String district,
            @RequestParam String bloodGroup) {
        return service.search(district, bloodGroup);
    }
}
