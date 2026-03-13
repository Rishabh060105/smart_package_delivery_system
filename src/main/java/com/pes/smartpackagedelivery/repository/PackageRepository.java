package com.pes.smartpackagedelivery.repository;

import com.pes.smartpackagedelivery.model.Package;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PackageRepository extends JpaRepository<Package, Long> {
    boolean existsByTrackingId(String trackingId);
}
