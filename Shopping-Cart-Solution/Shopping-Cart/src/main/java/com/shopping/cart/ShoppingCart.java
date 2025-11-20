package com.shopping.cart;

import java.util.*;

public class ShoppingCart {

	private Client client;
	private List<CartItem> items = new ArrayList<>();

	public ShoppingCart(Client client) {
		this.client = client;
	}

	public void addItem(ProductType t, int q) {
		items.add(new CartItem(t, q));
	}

	public double calculateTotal() {
		return items.stream().mapToDouble(i -> client.getPrice(i.getProductType()) * i.getQuantity()).sum();
	}

	public List<CartItem> getItems() {
		return items;
	}

}