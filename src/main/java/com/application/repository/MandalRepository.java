package com.application.repository;

import com.application.entity.Mandal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MandalRepository extends JpaRepository<Mandal, Integer> {
    
    // Method to find Mandals by District for your cascading dropdown
    List<Mandal> findByDistrictDistrictId(int districtId);
}