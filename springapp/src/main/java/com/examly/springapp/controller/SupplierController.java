package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Supplier;
import com.examly.springapp.service.SupplierService;

@RestController
@RequestMapping("/api")
public class SupplierController {

    @Autowired
    private SupplierService service;

    @PostMapping("/suppliers")
    public ResponseEntity<Supplier> storeSupplier(@RequestBody Supplier supplier) {
        return new ResponseEntity<>(
                service.saveSupplier(supplier),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/suppliers")
    public ResponseEntity<List<Supplier>> getAllSuppliers() {
        return new ResponseEntity<>(
                service.getAllSuppliers(),
                HttpStatus.OK
        );
    }

    @GetMapping("/suppliers/{supplierId}")
    public ResponseEntity<Supplier> getSupplierById(@PathVariable Long supplierId) {

        return service.getSupplierById(supplierId)
                .map(supplier -> new ResponseEntity<>(supplier, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/suppliers/{supplierId}")
    public ResponseEntity<Supplier> updateSupplier(
            @PathVariable Long supplierId,
            @RequestBody Supplier updatedSupplier) {

        return service.updateSupplier(supplierId, updatedSupplier)
                .map(supplier -> new ResponseEntity<>(supplier, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}

