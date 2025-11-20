------------------------------------------------------------------------------------------------------------------------------------------------------

Shopping Cart – Coding Assignment:

This project is a Java-based implementation of a shopping cart system for a product sales company.  
It allows two types of clients Individual and Professional and calculates the total price of the items in the cart based on the pricing rules.

------------------------------------------------------------------------------------------------------------------------------------------------------

Technologies Used:
	- Java 8+
	- Maven
	- JUnit 5

------------------------------------------------------------------------------------------------------------------------------------------------------

- Supports two client types:
  - Individual
  - Professional (with revenue-based pricing)
- Supports three product types:
  - High-End Phone
  - Mid-Range Phone
  - Laptop
- Dynamic user input (client details, product selection, quantity)
- Auto price calculation based on client type and revenue
- Cart summary with line totals
- Unit tests for business logic

------------------------------------------------------------------------------------------------------------------------------------------------------

Project Structure:

src/main/java/com/shopping/cart/...
	CartItem.java
	Client.java
	IndividualClient.java
	Main.java
	ProductType.java
	ProfessionalClient.java
	ShoppingCart.java
src/test/java/com/shopping/cart/ShoppingCartTest.java

------------------------------------------------------------------------------------------------------------------------------------------------------

How to Run:

After extracting the zip open command prompt from Shopping-Cart folder and Run the executable JAR using below command:

java -jar target/Shopping-Cart-0.0.1-SNAPSHOT.jar

You will be prompted to:
- Enter client details  
- Select products  
- Enter quantities  
- View cart summary  
- View total price  

------------------------------------------------------------------------------------------------------------------------------------------------------

To run the test cases use:

mvn test

------------------------------------------------------------------------------------------------------------------------------------------------------
