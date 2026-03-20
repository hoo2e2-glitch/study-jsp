package com.app.vo;

import java.util.Objects;

public class ProductVO {
	
	private Long ID;
	private String name;
	private int price;
	private int stock;
	
	public ProductVO() {;}

	public ProductVO(Long iD, String name, int price, int stock) {
		super();
		ID = iD;
		this.name = name;
		this.price = price;
		this.stock = stock;
	}

	public Long getID() {
		return ID;
	}

	public void setID(Long iD) {
		ID = iD;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	@Override
	public String toString() {
		return "ProductVO [ID=" + ID + ", name=" + name + ", price=" + price + ", stock=" + stock + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(ID);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ProductVO other = (ProductVO) obj;
		return Objects.equals(ID, other.ID);
	}
	
	
	
}
