package com.nihal.simpleWebapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nihal.simpleWebapp.data.Productdata;
import com.nihal.simpleWebapp.service.ProductService;

@RestController
public class Productcontroller {
	@Autowired
	
	ProductService  service;
	
	@RequestMapping("/products")
	public List<Productdata> getProducts() {
		return service.getProducts();
	}
}
