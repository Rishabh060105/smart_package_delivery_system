package com.pes.smartpackagedelivery.service;

import com.pes.smartpackagedelivery.model.Package;
import com.pes.smartpackagedelivery.repository.PackageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PackageService {

    private final PackageRepository packageRepository;

    @Autowired
    public PackageService(PackageRepository packageRepository) {
        this.packageRepository = packageRepository;
    }

    public List<Package> getAllPackages() {
        return packageRepository.findAll();
    }

    public void savePackage(Package pkg) {
        // Prevent duplicate tracking ID
        if (packageRepository.existsByTrackingId(pkg.getTrackingId())) {
            throw new IllegalArgumentException("Tracking ID already exists: " + pkg.getTrackingId());
        }

        // Ensure required fields are not empty
        if (pkg.getTrackingId() == null || pkg.getTrackingId().trim().isEmpty() ||
                pkg.getSenderName() == null || pkg.getSenderName().trim().isEmpty() ||
                pkg.getReceiverName() == null || pkg.getReceiverName().trim().isEmpty() ||
                pkg.getDestinationCity() == null || pkg.getDestinationCity().trim().isEmpty() ||
                pkg.getDeliveryStatus() == null || pkg.getDeliveryStatus().trim().isEmpty()) {

            throw new IllegalArgumentException("All fields are required");
        }

        packageRepository.save(pkg);
    }
}
