package restAssuredTraining;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
//https://jsonplaceholder.typicode.com/users/1  

import org.testng.annotations.Test;

public class pathAndQuerry {
	
	@Test()
	
	void Path()
	{
		given()
		.pathParam("id", 1)
		
		
		.when()
		.get("https://jsonplaceholder.typicode.com/users/{id}")
		
		.then()
		.statusCode(200)
		.log().all();
	}
// qurry https://jsonplaceholder.typicode.com/posts?userId=1 
	@Test()
	
	void qurry()
	{
		given()
		.pathParam("path", "posts")
		.queryParam("userId", 1)
		.when()
		.get("https://jsonplaceholder.typicode.com/{path}")
		.then()
		.log().all();
	}

}
