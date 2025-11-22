package com.example.discount_calculator.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.discount_calculator.pojo.DiscountRequest;
import com.example.discount_calculator.service.DiscountService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/discount")
public class DiscountController {

	@Value("${my.key}")
	private String myKey;

	private DiscountService discountService;

	public DiscountController(DiscountService discountService) {
		this.discountService = discountService;

		log.info("Value of my.key: {}", myKey);
	}

	@PostMapping("/calculate")
	public double calculateDiscount(@RequestBody DiscountRequest request) {

		log.info("Inside Controller class | request: {}", request);
		return discountService.calculatePayableAmount(request.getMrp(), request.getDiscountPercentage());
	}
}