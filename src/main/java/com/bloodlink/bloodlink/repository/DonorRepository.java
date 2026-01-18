package com.bloodlink.bloodlink.repository;


import com.bloodlink.bloodlink.entity.Donor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DonorRepository extends JpaRepository<Donor, Long> {
    List<Donor> findByDistrictAndBloodGroup(String district, String bloodGroup);
}
