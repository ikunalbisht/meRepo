package api;

import static io.restassured.RestAssured.*;

import java.io.IOException;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import pojoPack.Udemy;


public class RestPracDeSerialTest {
	
//	@Test
	public void testCase() throws IOException {
		
		String resp = given().baseUri("https://rahulshettyacademy.com/").formParam("grant_type", "grant_type")
		.formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		.when().post("oauthapi/oauth2/resourceOwner/token")
		.then().assertThat().statusCode(200).log().all().extract().asString();
		
		JsonPath j = new JsonPath(resp);
		
		String accToken = j.getString("access_token");
		
		System.out.println(accToken);
		
		Udemy find = given().queryParam("access_token", accToken)
		.when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails")
		.then().extract().response().as(Udemy.class);
		
		System.out.println("--------------Deserialization Achieved------------");
		
		System.out.println(find.getExpertise());
		System.out.println(find.getInstructor());
		System.out.println(find.getCourses().getWebAutomation().get(1).getCourseTitle());
		System.out.println(find.getCourses().getWebAutomation().get(1).getPrice());
		System.out.println(find.getCourses().getMobile().get(0).getCourseTitle());
		System.out.println(find.getCourses().getMobile().get(0).getPrice());
		
		find.getCourses().getMobile().size();
		
	}
	
	
	@Test(groups = "demo")
	public void demoTestCase1() {
		
		System.out.println("demo Test case 1 executed.");
	}
	
	
	@Test(groups = "demo")
	public void demoTestCase2() {
		System.out.println("demo test case 2 executed.");
	}
	
}


