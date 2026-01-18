package com.bloodlink.bloodlink.service;


import com.bloodlink.bloodlink.entity.Donor;
import com.bloodlink.bloodlink.repository.DonorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonorService {

    private final DonorRepository repo;

    public DonorService(DonorRepository repo) {
        this.repo = repo;
    }

    public Donor save(Donor donor) {
        return repo.save(donor);
    }

    public List<Donor> search(String district, String bloodGroup) {
        return repo.findByDistrictAndBloodGroup(district, bloodGroup);
    }
}
