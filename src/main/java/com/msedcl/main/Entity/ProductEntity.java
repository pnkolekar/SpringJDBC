package com.msedcl.main.Entity;

public class ProductEntity {

	private int prodID;
	private String prodName;
	private int prize;
	public ProductEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ProductEntity(int prodID, String prodName, int prize) {
		super();
		this.prodID = prodID;
		this.prodName = prodName;
		this.prize = prize;
	}
	public int getProdID() {
		return prodID;
	}
	public void setProdID(int prodID) {
		this.prodID = prodID;
	}
	public String getProdName() {
		return prodName;
	}
	public void setProdName(String prodName) {
		this.prodName = prodName;
	}
	public int getPrize() {
		return prize;
	}
	public void setPrize(int prize) {
		this.prize = prize;
	}
	@Override
	public String toString() {
		return "ProductEntity [prodID=" + prodID + ", prodName=" + prodName + ", prize=" + prize + "]";
	}
	
	
}
