package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.service.PurchaseOrderItemService;

@RestController
@RequestMapping("/api/purchase-order-items")
public class PurchaseOrderItemController {

    @Autowired
    private PurchaseOrderItemService service;

    @PostMapping
    public ResponseEntity<PurchaseOrderItem> storePurchaseOrder(
            @RequestBody PurchaseOrderItem purchaseOrderItem) {

        return new ResponseEntity<>(
                service.savePurchaseOrderItem(purchaseOrderItem),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/order/{purchaseOrderId}")
    public ResponseEntity<List<PurchaseOrderItem>> getPurchaseOrderItemsByOrderId(
            @PathVariable Long purchaseOrderId) {

        List<PurchaseOrderItem> items =
                service.getItemsByPurchaseOrderId(purchaseOrderId);

        return new ResponseEntity<>(items, HttpStatus.OK);
    }
}

