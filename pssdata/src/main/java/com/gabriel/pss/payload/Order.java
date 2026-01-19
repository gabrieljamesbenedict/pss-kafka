package com.gabriel.pss.payload;

import lombok.Data;

@Data
public class Order {

    int orderId;

    int quantity;
    float unitCost;

    String customerName;
    String paymentStatus;

}
