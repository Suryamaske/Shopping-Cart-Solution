package com.shopping.cart;

public class CartItem {
	private ProductType type;
	private int qty;

	public CartItem(ProductType type, int qty) {
		this.type = type;
		this.qty = qty;
	}

	public ProductType getProductType() {
		return type;
	}

	public int getQuantity() {
		return qty;
	}
}