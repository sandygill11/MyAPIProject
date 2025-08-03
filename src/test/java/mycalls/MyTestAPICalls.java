package mycalls;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class MyTestAPICalls {

	@Test
	public void testGetAllProducts() {

		Response response = RestAssured.given().header("Content-Type", "application/x-www-form-urlencoded")
				.header("Accept", "*/*").when().get("https://fakestoreapi.com/products");

		System.out.println(response.getBody().asPrettyString());
	}

	@Test
	public void testAddNewProduct() {

		String requestBody = "{\n" + "  \"id\": 34,\n" + "  \"title\": \"ToyStory\",\n" + "  \"price\": 10.50,\n"
				+ "  \"description\": \"Cool Movie\",\n" + "  \"category\": \"Animation\",\n"
				+ "  \"image\": \"http://toystory.com\"\n" + "}";

		Response response = RestAssured.given().header("Content-Type", "application/json").body(requestBody).when()
				.post("https://fakestoreapi.com/products");

		System.out.println(response.getBody().asPrettyString());
	}

	@Test
	public void testGetSingleProduct() {

		Response response = RestAssured.given().header("Content-Type", "application/x-www-form-urlencoded")
				.header("Accept", "*/*").when().get("https://fakestoreapi.com/products/5");

		System.out.println(response.getBody().asPrettyString());

	}

}












