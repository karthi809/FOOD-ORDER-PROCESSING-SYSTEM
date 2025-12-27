package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.service.CustomerReturnService;

@RestController
@RequestMapping("/api/customer-returns")
public class CustomerReturnController {

    @Autowired
    private CustomerReturnService service;

    @PostMapping
    public ResponseEntity<CustomerReturn> addCust(@RequestBody CustomerReturn customerReturn) {
        return new ResponseEntity<>(service.store(customerReturn), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CustomerReturn>> getAllCust() {
        List<CustomerReturn> customerReturns = service.getAll();
        if (customerReturns.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(customerReturns, HttpStatus.OK);
    }

    @GetMapping("/{customerReturnId}")
    public ResponseEntity<CustomerReturn> getCustId(@PathVariable Long customerReturnId) {
        return service.getById(customerReturnId)
                .map(data -> new ResponseEntity<>(data, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}
