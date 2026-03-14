package com.abes.entity;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
@Table(name="abes_order")
public class Order {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="order_id")
    private Integer orderId;
    private LocalDate orderDate;
    private Double orderAmt;

    @ManyToOne
    @JoinColumn(name="customer_id")
    private Customer customer;

    public Integer getOrderId() {
        return orderId;
    }
    public LocalDate getOrderDate() {
        return orderDate;
    }
    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }
    public Double getOrderAmt() {
        return orderAmt;
    }
    public void setOrderAmt(Double orderAmt) {
        this.orderAmt = orderAmt;
    }
    public Customer getCustomer() {
        return customer;
    }
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", orderDate=" + orderDate + ", orderAmt=" + orderAmt + ", customer="
				+ customer + "]";
	}
}