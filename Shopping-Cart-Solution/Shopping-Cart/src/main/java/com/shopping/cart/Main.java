package com.shopping.cart;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Select client type:");
			System.out.println("1. Individual");
			System.out.println("2. Professional");
			int clientChoice = sc.nextInt();
			sc.nextLine();

			Client client = null;

			if (clientChoice == 1) {
				System.out.print("Enter Client ID: ");
				String clientId = sc.nextLine();
				System.out.print("Enter First Name: ");
				String firstName = sc.nextLine();
				System.out.print("Enter Last Name: ");
				String lastName = sc.nextLine();

				client = new IndividualClient(clientId, firstName, lastName);
			} else if (clientChoice == 2) {
				System.out.print("Enter Client ID: ");
				String clientId = sc.nextLine();
				System.out.print("Enter Company Name: ");
				String companyName = sc.nextLine();
				System.out.print("Enter VAT No (optional, press Enter to skip): ");
				String vat = sc.nextLine();
				System.out.print("Enter Business Registration Number: ");
				String regNum = sc.nextLine();
				System.out.print("Enter Annual Revenue: ");
				double revenue = sc.nextDouble();

				client = new ProfessionalClient(clientId, companyName, vat, regNum, revenue);
			} else {
				System.out.println("Invalid selection!");
				return;
			}

			ShoppingCart cart = new ShoppingCart(client);

			boolean addMore = true;
			while (addMore) {
				System.out.println("\nSelect product:");
				System.out.println("1. HIGH_END_PHONE");
				System.out.println("2. MID_RANGE_PHONE");
				System.out.println("3. LAPTOP");

				int productChoice = sc.nextInt();
				ProductType productType = null;

				switch (productChoice) {
				case 1:
					productType = ProductType.HIGH_END_PHONE;
					break;
				case 2:
					productType = ProductType.MID_RANGE_PHONE;
					break;
				case 3:
					productType = ProductType.LAPTOP;
					break;
				default:
					System.out.println("Invalid choice!");
					continue;
				}

				System.out.print("Enter quantity: ");
				int qty = sc.nextInt();

				cart.addItem(productType, qty);

				System.out.print("Add more items? (y/n): ");
				addMore = sc.next().equalsIgnoreCase("y");
			}

			System.out.println("\n===== CLIENT SUMMARY =====");
			if (client instanceof IndividualClient) {
				IndividualClient c = (IndividualClient) client;
				System.out.println("Client Type : Individual");
				System.out.println("Client ID   : " + c.getClientId());
				System.out.println("Name        : " + c.getFirstName() + " " + c.getLastName());
			} else if (client instanceof ProfessionalClient) {
				ProfessionalClient c = (ProfessionalClient) client;
				System.out.println("Client Type : Professional");
				System.out.println("Client ID   : " + c.getClientId());
				System.out.println("Company     : " + c.getCompanyName());
				System.out.println("VAT         : " + (c.getVatNumber().isEmpty() ? "N/A" : c.getVatNumber()));
				System.out.println("Reg Number  : " + c.getRegistrationNumber());
				System.out.println("Revenue     : " + c.getAnnualRevenue());
			}

			System.out.println("\n===== CART SUMMARY =====");
			System.out.printf("%-20s %-10s %-12s %-12s%n", "Product", "Quantity", "Unit Price", "Line Total");

			for (CartItem item : cart.getItems()) {
				double unitPrice = client.getPrice(item.getProductType());
				double lineTotal = unitPrice * item.getQuantity();

				System.out.printf("%-20s %-10d €%-11.2f €%-11.2f%n", item.getProductType(), item.getQuantity(),
						unitPrice, lineTotal);
			}

			double total = cart.calculateTotal();
			System.out.println("\n===========================");
			System.out.println("TOTAL PRICE: €" + total);
		}

		System.out.println("===========================");
	}
}