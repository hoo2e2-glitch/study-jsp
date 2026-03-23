package com.app.vo;

import java.util.Objects;

public class ProductVO {
	
	private Long iD;
	private String productName;
	private int productPrice;
	private int productStock;
	
	
	public ProductVO() {;}


	public ProductVO(Long iD, String productName, int productPrice, int productStock) {
		super();
		this.iD = iD;
		this.productName = productName;
		this.productPrice = productPrice;
		this.productStock = productStock;
	}


	public Long getiD() {
		return iD;
	}


	public void setiD(Long iD) {
		this.iD = iD;
	}


	public String getProductName() {
		return productName;
	}


	public void setProductName(String productName) {
		this.productName = productName;
	}


	public int getProductPrice() {
		return productPrice;
	}


	public void setProductPrice(int productPrice) {
		this.productPrice = productPrice;
	}


	public int getProductStock() {
		return productStock;
	}


	public void setProductStock(int productStock) {
		this.productStock = productStock;
	}


	@Override
	public String toString() {
		return "ProductVO [iD=" + iD + ", productName=" + productName + ", productPrice=" + productPrice
				+ ", productStock=" + productStock + "]";
	}


	@Override
	public int hashCode() {
		return Objects.hash(iD);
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
		return Objects.equals(iD, other.iD);
	}
	
	
	

}
