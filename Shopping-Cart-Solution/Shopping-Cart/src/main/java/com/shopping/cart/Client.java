package com.shopping.cart;

public abstract class Client {

	protected String clientId;

	public Client(String clientId) {
		this.clientId = clientId;
	}

	public abstract double getPrice(ProductType type);

	public String getClientId() {
		return clientId;
	}
}