package com.shopping.cart;

public class IndividualClient extends Client {

	private String firstName;
	private String lastName;

	public IndividualClient(String clientId, String fn, String ln) {
		super(clientId);
		this.firstName = fn;
		this.lastName = ln;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	@Override
	public double getPrice(ProductType type) {
		switch (type) {
		case HIGH_END_PHONE:
			return 1500;
		case MID_RANGE_PHONE:
			return 800;
		case LAPTOP:
			return 1200;
		default:
			throw new IllegalArgumentException();
		}
	}
}