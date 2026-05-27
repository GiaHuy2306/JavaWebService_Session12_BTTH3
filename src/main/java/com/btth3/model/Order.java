package com.btth3.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Order {
    // Getter và Setter
    private Long id;
    private String customerName;
    private String product;
    private Integer quantity;
    private Double totalAmount;

    public Order() {}

    public Order(Long id, String customerName, String product, Integer quantity, Double totalAmount) {
        this.id = id;
        this.customerName = customerName;
        this.product = product;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
    }

}
