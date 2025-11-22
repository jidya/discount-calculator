package com.example.discount_calculator.pojo;

import lombok.Data;

@Data
public class DiscountRequest {
    private double mrp;
    private double discountPercentage;

}
