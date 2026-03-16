package api;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import java.util.List;
import java.util.Map;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojoPack.Cordinates;
import pojoPack.Gmap;
import pojoPack.RespPostPojo;

public class RestPracGoogleTest {
	
	RequestSpecification reqSpec = new RequestSpecBuilder().addHeader("Content-Type", "application/json").setBaseUri("https://rahulshettyacademy.com").addQueryParam("key", "qaclick123").build();
	ResponseSpecification respSpec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
	
	String placeID;
	
	@Test(priority=-1)
	public void addLocationTest() {
		System.out.println("-----------------add location--------------------");
		Cordinates cor = new Cordinates();
		cor.setLat(-38.383494); cor.setLng(33.427362);

		Gmap obj = new Gmap();

		obj.setLocation(cor);
		obj.setAccuracy(50);
		obj.setName("Frontline house");
		obj.setPhone_number("(+91)983 893 3937");
		obj.setAddress("29, side layout, cohen 09");
		obj.setTypes(List.of("shoe park","shop"));
		obj.setWebsite("http://google.com");
		obj.setLanguage("French-IN");

		RespPostPojo postResp = given().spec(reqSpec).body(obj).when().post("/maps/api/place/add/json")
				.then().spec(respSpec).extract().as(RespPostPojo.class);
		//.as(new TypeRef<Map<String, Object>>() {}); // Extracts directly to Map

		System.out.println(postResp.getStatus());
		placeID = postResp.getPlace_id();
		
	}
	
	@Test(priority=1, enabled = true)
	public void getLocation() {
		System.out.println("-------------get location---------------");
		
		Map<String, Object> map = given().spec(reqSpec).queryParam("place_id", placeID).when().get("/maps/api/place/get/json")
		.then().spec(respSpec).extract().as(new TypeRef<Map<String, Object>>(){});
		
		for(Map.Entry<String, Object> set : map.entrySet()) {
			
			System.out.println(set.getKey()+" : "+ set.getValue() );
		}
		
		Map<String, Double> loc = (Map<String, Double>) map.get("location");
		System.out.println(loc.get("latitude")); System.out.println(loc.get("longitude"));
		
	}
	
	@Test
	public void updateLocation() {
		
		System.out.println("------------------update location---------------------");
		
		Map<String, String> obj = given().spec(reqSpec).queryParam("place_id", placeID).body("{\r\n"
				+ "  \"place_id\" : \""+placeID+"\",\r\n"
				+ "  \"address\" : \"70 winter walk, USA\",\r\n"
				+ "  \"key\" : \"qaclick123\"\r\n"
				+ "}\r\n"
				+ "").when().put("/maps/api/place/update/json")
		.then().spec(respSpec).extract().response().as(new TypeRef<Map<String, String>>(){});
		
		for(Map.Entry<String, String> entry : obj.entrySet()) {
			System.out.println(entry.getKey()+" : "+entry.getValue());
		}
		
	}
	
	@Test(priority=10, enabled = true)
	public void deleteLocation() {
		System.out.println("--------delete location--------");
		String statusLine = given().spec(reqSpec).body(placeID).when().post("/maps/api/place/delete/json")
		.then().spec(respSpec).extract().statusLine();
		System.out.println(statusLine);
		Assert.assertTrue(statusLine.contains("OK"));
	}
	
	
	@Test(groups = "demo")
	public void demoTestCase3() {
		System.out.println("demo test case 3 executed.");
	}
	

}
