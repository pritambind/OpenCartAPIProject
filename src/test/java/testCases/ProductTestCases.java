package testCases;
import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.MatcherAssert.assertThat;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import io.restassured.http.ContentType;
import payloads.Payload;
import pojo.Cart;
import pojo.Product;
import routes.Routes;

public class ProductTestCases extends BaseClass{
	
//	@Test
	public void getAllProducts() {
		
		given()
		
		.when()
			.get(Routes.GET_ALL_PRODUCTS)
		.then()
			.statusCode(200)
			.log().body();		
		
	}
	
	@Test
	public void getProdById() {
		
		int prodid = configreader.getIntProperty("productId");
		
		given()
			.pathParam("id",prodid)
		.when()
			.get(Routes.GET_PRODUCT_BY_ID)
		.then()
			.statusCode(200)
			.log().body();
		
	}
	
	@Test
	public void createProd() {
		Product newProd = Payload.productPayload();
		
		int prodid = given()
			.contentType(ContentType.JSON)
			.body(newProd)
		.when()
			.post(Routes.CREATE_PRODUCT)
		.then()
			.log().body()
			.statusCode(201)
			.body("id",notNullValue())
			.body("title", notNullValue())
			.extract().jsonPath().getInt("id");
		
	}
	
	@Test
	public void updateProd() {
		int prodid = configreader.getIntProperty("productId");
		
		Product updatePayload = Payload.productPayload();
		System.out.println(updatePayload);
		
		given()
			.pathParam("id", prodid)
			.contentType(ContentType.JSON)
			.body(updatePayload)
		.when()
			.put(Routes.UPDATE_PRODUCT)
		.then()
			.log().body()
			.statusCode(200)
			.body("title",equalTo(updatePayload.getTitle()));
	}
	
	@Test
	public void deleteProd() {
		
		int prodId = configreader.getIntProperty("productId");
		
		given()
			.pathParam("id",prodId)
		.when()
			.delete(Routes.DELETE_PRODUCT)
		.then()
			.statusCode(200);
	}
	
	
	//carts
	
	@Test
	public void getCart() {
		
		given()
		
		.when()
			.get(Routes.GET_ALL_CARTS)
		.then()
			.statusCode(200)
			.log().body();
		
	}
	
	@Test
	public void createCart() {
		
		int userId = configreader.getIntProperty("userId");
		
		Cart newcart = Payload.cartPayload(userId);
		
		int cartId = given()
			.contentType(ContentType.JSON)
			.body(newcart)
		
		.when()
			.post(Routes.CREATE_CART)
		.then()
			.statusCode(201)
			.log().body()
			.body("id",notNullValue())
			.extract().jsonPath().getInt("id");	
		
	}
	
	@Test
	public void updateCart() {
		int userId = configreader.getIntProperty("userId");
		
		Cart newcart = Payload.cartPayload(userId);
		System.out.println(newcart);
		int cartid = configreader.getIntProperty("cartId");
		
		given()
			.pathParam("id", cartid)
		.when()
			.put(Routes.UPDATE_CART)
		.then()
			.statusCode(200)
			.log().body();
//			.body("userId",equalTo(newcart.getUserId()));
		
	}
	
	@Test
	public void getCartByDateRange() {
		String startDate = configreader.getProperty("startdate");
		String enddate = configreader.getProperty("enddate");
		
		Response response=given()
			.pathParam("startDate", startDate)
			.pathParam("endDate", enddate)
		.when()
			.get(Routes.GET_CARTS_BY_DATE_RANGE)
		.then()
			.log().body()
			.statusCode(200)
			.extract().response();
		
		List<String> cartDates = response.jsonPath().getList("date");
		
		assertThat(isCartDateWithinRange(cartDates,startDate,enddate),is(true));
			
	}
}
