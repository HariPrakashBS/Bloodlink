package com.bloodlink.bloodlink.service;



import com.bloodlink.bloodlink.entity.BloodRequest;
import com.bloodlink.bloodlink.repository.BloodRequestRepository;
import org.springframework.stereotype.Service;

@Service
public class BloodRequestService {

    private final BloodRequestRepository repo;

    public BloodRequestService(BloodRequestRepository repo) {
        this.repo = repo;
    }

    public BloodRequest save(BloodRequest request) {
        return repo.save(request);
    }
}
