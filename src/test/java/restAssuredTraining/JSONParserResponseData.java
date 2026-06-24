package restAssuredTraining;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
public class JSONParserResponseData {
	
	
	//@Test()
	
	void JOSONBody()
	{
		
		given()
	.when()
	.get ("http://localhost:3000/store")
	.then()
	.log().body();
		
	}
	
	//@Test()
	
	void bodydatfinder()
	{
		given()
			.contentType("ContentType.JSON")
		.when()
			.get("http://localhost:3000/store")
		.then()
			.statusCode(200)
			.body("book[3].title",equalTo("The Hobbit"));
	}
	
	@Test()
	
	void JASONOBject()
	{
		
		
		   Response res = given()
		            .header("Accept", "application/json")
		        .when()
		            .get("http://localhost:3000/store");

		    JSONObject ob = new JSONObject(res.asString());
		    JSONArray books = ob.getJSONArray("book");  // no getJSONObject("store") needed

		    for (int i = 0; i < books.length(); i++)
		    {
		        String title  = books.getJSONObject(i).getString("title");
		        String author = books.getJSONObject(i).getString("author");
		        double price  = books.getJSONObject(i).getDouble("price");

		        System.out.println(title + " | " + author + " | " + price);
		    }
		}
}

