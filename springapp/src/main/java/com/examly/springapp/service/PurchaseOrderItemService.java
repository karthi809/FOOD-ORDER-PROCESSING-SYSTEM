package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.repository.PurchaseOrderItemRepo;

@Service
public class PurchaseOrderItemService {

    @Autowired
    private PurchaseOrderItemRepo repo;

    public PurchaseOrderItem savePurchaseOrderItem(PurchaseOrderItem item) {
        return repo.save(item);
    }

    public List<PurchaseOrderItem> getItemsByPurchaseOrderId(Long purchaseOrderId) {
        return repo.findByPurchaseOrder_PurchaseOrderId(purchaseOrderId);
    }
}

