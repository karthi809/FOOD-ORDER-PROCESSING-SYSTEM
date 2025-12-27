package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class CustomerReturn {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long customerReturnId;

    private String returnDate;

    private Integer quantity;

    private String reason;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    public CustomerReturn() {
    }

    public CustomerReturn(Long customerReturnId, String returnDate, Integer quantity, String reason, Product product) {
        this.customerReturnId = customerReturnId;
        this.returnDate = returnDate;
        this.quantity = quantity;
        this.reason = reason;
        this.product = product;
    }

    public Long getCustomerReturnId() {
        return customerReturnId;
    }

    public void setCustomerReturnId(Long customerReturnId) {
        this.customerReturnId = customerReturnId;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}

