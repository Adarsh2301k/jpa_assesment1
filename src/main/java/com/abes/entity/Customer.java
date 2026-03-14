package com.abes.entity;

import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name="abes_cust")
public class Customer {

    @Id
    @Column(name="customer_id")
    private Integer customerId;

    @Column(name="customer_name",nullable=false)
    private String customerName;

    @OneToMany(mappedBy="customer")
    private List<Order> orders;

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
}