package api;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import bodyLoad.Payload;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import pojoPack.OrderDetails;
import pojoPack.OrderResponse;
import pojoPack.Orders;
import tools.jackson.databind.ObjectMapper;

public class RestPracShopTest {

	RequestSpecification reqSpec = new RequestSpecBuilder().setRelaxedHTTPSValidation().setBaseUri("https://rahulshettyacademy.com")
			.setContentType(ContentType.JSON).build();

	private String userId;

	private String authToken;

	private String productId;
	
	@Test
	public void LoginApp() {
		
		System.out.println("---------------login call------------------");

		Map<String, String> resp = given().spec(reqSpec)
				.body(Payload.getLoginBody("meonlineac@gmail.com", "Overcome13")).when().post("/api/ecom/auth/login/")
				.then().assertThat().statusCode(200).extract().response().as(new TypeRef<Map<String, String>>() {
				});

		userId = resp.get("userId");
		authToken = resp.get("token");
		for (Map.Entry<String, String> entry : resp.entrySet()) {

			System.out.println(entry.getKey() + " : " + entry.getValue());

		}

		Assert.assertTrue(resp.get("message").equalsIgnoreCase("Login Successfully"), "#error: could not login.");
	}

	@Test(priority = 1)
	public void addProduct() {
		System.out.println("---------------Add product call------------------");

		Map<String, String> resp = given().baseUri("https://rahulshettyacademy.com").header("Authorization", authToken)
				.formParam("productName", "qwerty")
				.formParam("productAddedBy", userId)
				.formParam("productCategory", "fashion")
				.formParam("productSubCategory", "shirts")
				.formParam("productPrice", "11500")
				.formParam("productDescription", "Addias Originals")
				.formParam("productFor", "women")
				.multiPart("productImage", new File(System.getProperty("user.dir")+"\\src\\test\\resources\\image\\women_shirt.jpg"))
				.when().post("/api/ecom/product/add-product").then()
				.contentType(ContentType.JSON).extract().response().as(new TypeRef<Map<String, String>>() {
				});

		for (Map.Entry<String, String> entry : resp.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}

		productId = resp.get("productId");

	}
	
	@Test(priority = 2)
	public void createOrder() { //{"orders":[{"country":"India","productOrderedId":"6960eae1c941646b7a8b3ed3"}]}
		
		System.out.println("-------------------create order call--------------------");
		
		ObjectMapper mapper = new ObjectMapper();
		
		String jsonPayload = "{\r\n"
				+ "  \"orders\": [\r\n"
				+ "    {\r\n"
				+ "      \"country\": \"India\",\r\n"
				+ "      \"productOrderedId\": \""+productId+"\"\r\n"
				+ "    },\r\n"
				+ "    {\r\n"
				+ "      \"country\": \"Australia\",\r\n"
				+ "      \"productOrderedId\": \""+productId+"\"\r\n"
				+ "    }\r\n"
				+ "  ]\r\n"
				+ "}";
		Orders payload = mapper.readValue(jsonPayload, Orders.class);  //passing payload as string of json content & mapping to POJO.class
		
		 OrderResponse obj = given().spec(reqSpec).header("Authorization", authToken).body(payload).when().post("/api/ecom/order/create-order")
		.then().extract().response().as(OrderResponse.class);
		 
		 System.out.println(" Product IDs : "+obj.getProductOrderId());
		 System.out.println(" Order IDs " + obj.getOrders());
		 System.out.println(" Order Confirmation :  "+obj.getMessage());
	}
	
	
	
	@Test(priority = 3, enabled = true)
	public void deleteProduct() { //  https://rahulshettyacademy.com/api/ecom/product/delete-product/{{productId}}
		System.out.println("---------------Delete call------------------");
		
		Map<String, String> resp = given().spec(reqSpec).header("Authorization", authToken).pathParam("key", productId)
		.when().delete("/api/ecom/product/delete-product/{key}")
		.then().statusCode(200).extract().response().as(new TypeRef<Map<String, String>>(){});
		
		String msg = resp.get("message");
		System.out.println(msg);
		
		Assert.assertTrue(msg.contains("Product Deleted Successfully"), "#error: Failed to validate delete msg.");
		
	}
	
	@Test(groups= "shop")
	public void demoTestCase4() {
		
		System.out.println("---->> executed demoTestCase4");
		
	}
	
	@Test (groups = "shop")
	public void demoTestCase5() {
		System.out.println("----->> executed demoTestCase5 ");
	}
	

}
