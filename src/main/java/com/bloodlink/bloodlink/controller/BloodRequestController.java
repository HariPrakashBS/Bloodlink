package com.bloodlink.bloodlink.controller;

import com.bloodlink.bloodlink.entity.BloodRequest;
import com.bloodlink.bloodlink.service.BloodRequestService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin
public class BloodRequestController {
     final BloodRequestService service;
    @Autowired
    public BloodRequestController(BloodRequestService service) {
        this.service = service;
    }

    @PostMapping("/save")
    public BloodRequest create(@RequestBody BloodRequest request) {
        return service.save(request);
    }
}
