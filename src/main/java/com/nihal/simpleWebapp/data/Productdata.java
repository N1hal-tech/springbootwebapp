package com.nihal.simpleWebapp.data;

import org.springframework.stereotype.Component;

@Component
public class Productdata {
	public int prodid;
	public String prodname;
	public int price;
	
	public Productdata() {
		
	}
	
	public Productdata(int prodid, String prodname, int price) {
		this.prodid = prodid;
		this.prodname = prodname;
		this.price = price;
	}
	public int getProdid() {
		return prodid;
	}
	public void setProdid(int prodid) {
		this.prodid = prodid;
	}
	public String getProdname() {
		return prodname;
	}
	public void setProdname(String prodname) {
		this.prodname = prodname;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}

}


