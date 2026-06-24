package restAssuredTraining;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.response.Response;
public class casche_Headers {
	
	
	////cookies 
	//@Test()
	
	void cookies()
	{
		Response coki=given()
		
		
		.when()
		.get("https://www.facebook.com/login/?next=https%3A%2F%2Fwww.facebook.com%2F");
	String value=coki.getCookie("fr");
	System.out.println("The value of coki is "  +value);
	
	
	}
	
	
	//headers
	
	@Test()
	
	void headers()
	{
		
		given()
		
		
		.when()
		.get("https://www.facebook.com/login/?next=https%3A%2F%2Fwww.facebook.com%2F")
		.then()
		.header("content-encoding", "gzip")
		.statusCode(200)
		.header("x-frame-options", "DENY");
		
	}
	

}
