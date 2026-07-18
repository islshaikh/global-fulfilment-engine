package model;

import lombok.Data;

import java.util.Date;

@Data
public class Product {


    private final String sku;
    private String productName;
    private double productPrice;
    private int stockCount;

    //add constructor
    public Product(String sku, String productName, double productPrice, int stockCount) {
        this.sku = sku;
        this.productName = productName;
        this.productPrice = productPrice;
        this.stockCount = stockCount;
    }
}
