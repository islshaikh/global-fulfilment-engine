package model;


import lombok.Data;

import java.util.Date;

@Data
public class Order {

    private String orderId;
    private String customerId;
    private final String tagetSku;
    private final int quantityOrders;

    //create constructor
    public Order(String orderId, String customerId, String tagetSku, int quantityOrders)
    {
        this.orderId = orderId;
        this.customerId = customerId;
        this.tagetSku = tagetSku;
        this.quantityOrders = quantityOrders;
    }


}
