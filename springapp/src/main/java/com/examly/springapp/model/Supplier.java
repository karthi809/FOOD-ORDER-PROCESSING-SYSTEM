package com.examly.springapp.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Supplier {
@Id
@GeneratedValue(strategy = GenerationType.AUTO)
private Long supplierId;
private String supplierName;
private String contactInfo;
private String address;
private String email;


public Supplier() {
}



public Supplier(Long supplierId, String supplierName, String contactInfo, String address,String email) {
    this.supplierId = supplierId;
    this.supplierName = supplierName;
    this.contactInfo = contactInfo;
    this.address = address;
    this.email=email;
}



public Long getSupplierId() {
    return supplierId;
}
public void setSupplierId(Long supplierId) {
    this.supplierId = supplierId;
}
public String getSupplierName() {
    return supplierName;
}
public void setSupplierName(String supplierName) {
    this.supplierName = supplierName;
}
public String getContactInfo() {
    return contactInfo;
}
public void setContactInfo(String contactInfo) {
    this.contactInfo = contactInfo;
}
public String getAddress() {
    return address;
}
public void setAddress(String address) {
    this.address = address;
}
public String getEmail(){
    return email;
}
public void setEmail(String email){
    this.email=email;
}




}
