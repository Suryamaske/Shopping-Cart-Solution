package com.shopping.cart;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ShoppingCartTest {

	@Test
	void testIndividual() {
		Client c = new IndividualClient("C1", "J", "D");
		ShoppingCart sc = new ShoppingCart(c);
		sc.addItem(ProductType.HIGH_END_PHONE, 1);
		sc.addItem(ProductType.MID_RANGE_PHONE, 2);
		assertEquals(1500 + 2 * 800, sc.calculateTotal());
	}

	@Test
	void testHighRevenue() {
		Client c = new ProfessionalClient("C2", "X", "Y", "Z", 15_000_000);
		ShoppingCart sc = new ShoppingCart(c);
		sc.addItem(ProductType.LAPTOP, 3);
		assertEquals(3 * 900, sc.calculateTotal());
	}

	@Test
	void testLowRevenue() {
		Client c = new ProfessionalClient("C3", "A", "B", "C", 5_000_000);
		ShoppingCart sc = new ShoppingCart(c);
		sc.addItem(ProductType.HIGH_END_PHONE, 2);
		sc.addItem(ProductType.LAPTOP, 1);
		assertEquals(2 * 1150 + 1000, sc.calculateTotal());
	}

	@Test
	void testEmptyCart() {
		Client c = new IndividualClient("C0", "A", "B");
		ShoppingCart sc = new ShoppingCart(c);
		assertEquals(0.0, sc.calculateTotal());
	}

	@Test
	void testMixedProducts() {
		Client c = new IndividualClient("C1", "John", "Doe");
		ShoppingCart sc = new ShoppingCart(c);

		sc.addItem(ProductType.HIGH_END_PHONE, 1);
		sc.addItem(ProductType.MID_RANGE_PHONE, 3);
		sc.addItem(ProductType.LAPTOP, 2);

		assertEquals(1500 + 2400 + 2400, sc.calculateTotal());
	}

	@Test
	void testProfessionalZeroRevenue() {
		Client c = new ProfessionalClient("C4", "Comp", "VAT", "REG", 0);
		ShoppingCart sc = new ShoppingCart(c);

		sc.addItem(ProductType.MID_RANGE_PHONE, 1);
		assertEquals(600, sc.calculateTotal());
	}

	@Test
	void testLargeQuantity() {
		Client c = new IndividualClient("C5", "A", "B");
		ShoppingCart sc = new ShoppingCart(c);

		sc.addItem(ProductType.HIGH_END_PHONE, 100);
		assertEquals(100 * 1500, sc.calculateTotal());
	}
}