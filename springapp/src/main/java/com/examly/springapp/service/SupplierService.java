package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepo repo;

    public Supplier saveSupplier(Supplier supplier) {
        return repo.save(supplier);
    }

    public List<Supplier> getAllSuppliers() {
        return repo.findAll();
    }

    public Optional<Supplier> getSupplierById(Long supplierId) {
        return repo.findById(supplierId);
    }

    public Optional<Supplier> updateSupplier(Long supplierId, Supplier updatedSupplier) {
        Optional<Supplier> existingOpt = repo.findById(supplierId);

        if (existingOpt.isPresent()) {
            Supplier supplier = existingOpt.get();
            supplier.setSupplierName(updatedSupplier.getSupplierName());
            supplier.setContactInfo(updatedSupplier.getContactInfo());
            supplier.setEmail(updatedSupplier.getEmail());
            supplier.setAddress(updatedSupplier.getAddress());

            return Optional.of(repo.save(supplier));
        }
        return Optional.empty();
    }
}

