package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.PurchaseOrderRepo;

@Service
public class PurchaseOrderService {

    @Autowired
    private PurchaseOrderRepo repo;

    public PurchaseOrder createPurchaseOrder(PurchaseOrder purchaseOrder) {
        return repo.save(purchaseOrder);
    }

    public List<PurchaseOrder> getAllPurchaseOrders() {
        return repo.findAll();
    }

    public Optional<PurchaseOrder> getPurchaseOrderById(Long id) {
        return repo.findById(id);
    }

    public Optional<PurchaseOrder> updatePurchaseOrder(Long id, PurchaseOrder updatedOrder) {
        Optional<PurchaseOrder> existingOpt = repo.findById(id);

        if (existingOpt.isPresent()) {
            PurchaseOrder existing = existingOpt.get();
            existing.setOrderNumber(updatedOrder.getOrderNumber());
            existing.setOrderDate(updatedOrder.getOrderDate());
            existing.setStatus(updatedOrder.getStatus());
            existing.setSupplier(updatedOrder.getSupplier());

            return Optional.of(repo.save(existing));
        }
        return Optional.empty();
    }
}

