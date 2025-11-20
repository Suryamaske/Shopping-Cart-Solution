package com.shopping.cart;

public class ProfessionalClient extends Client {

	private String companyName;
	private String vatNumber;
	private String registrationNumber;
	private double annualRevenue;

	public ProfessionalClient(String id, String cn, String vat, String brn, double rev) {
		super(id);
		this.companyName = cn;
		this.vatNumber = vat;
		this.registrationNumber = brn;
		this.annualRevenue = rev;
	}

	public String getCompanyName() {
		return companyName;
	}

	public String getVatNumber() {
		return vatNumber;
	}

	public String getRegistrationNumber() {
		return registrationNumber;
	}

	public double getAnnualRevenue() {
		return annualRevenue;
	}

	@Override
	public double getPrice(ProductType type) {
		boolean hr = annualRevenue > 10_000_000;
		switch (type) {
		case HIGH_END_PHONE:
			return hr ? 1000 : 1150;
		case MID_RANGE_PHONE:
			return hr ? 550 : 600;
		case LAPTOP:
			return hr ? 900 : 1000;
		default:
			throw new IllegalArgumentException();
		}
	}
}