package com.nihal.simpleWebapp.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.nihal.simpleWebapp.data.Productdata;

@Service
public class ProductService {
	List<Productdata> products = Arrays.asList(
	        new Productdata(101, "Iphone", 50000),
	        new Productdata(102, "Canon Camera", 70000),
	        new Productdata(103, "Shure Mic", 10000)
	);
	    public List<Productdata> getProducts(){
	        return products;
	    }
		}
