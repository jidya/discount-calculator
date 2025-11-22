package com.example.discount_calculator.service;

import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class DiscountService {
	

    public double calculatePayableAmount(double mrp, double discountPercentage) {
    	
    	log.info("Inside Service class | mrp: {}, discountPercentage: {}", mrp, discountPercentage);
        double discountAmount = (mrp * discountPercentage) / 100;
        double payableAmount= mrp - discountAmount;
        log.info("Calculated payable amount: {}", payableAmount);
        return payableAmount;
    }
}