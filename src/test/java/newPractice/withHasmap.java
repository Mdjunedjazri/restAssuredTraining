package newPractice;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import org.hamcrest.core.IsEqual;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import io.restassured.http.Header;

public class withHasmap {
	

// using hasmap	
//@Test()
void withHashmap()
{
	
	HashMap data= new HashMap();
	data.put("name", "juned");
	data.put("location", "mandya");
	data.put("phone", "123456");
	given()
	.contentType("application/json")
	.body(data)
	.when()
	.post("http://localhost:3000/students")
	
	.then()
	.log().all();
	
	
	
	given()
	.when()
	.delete("http://localhost:3000/students/BxuN9HlkRGY")
	.then()
	.statusCode(200)
	.body ("name", equalTo("juned")	)
	.log().all();
}
	
//using json.org
@Test()

	

	void withJsonboy()
	{
	
	JSONObject data= new JSONObject();
data.put("name", "areeb");
data.put("location", "nagamangala");
	data.put("phon", "987654");
	
	given()
	.contentType("application/json")
	.body(data.toString())
	.when()
	.post("http://localhost:3000/students")
	.then()
	.statusCode(201)
	.body("name", equalTo("areeb"))
	.log().all();
	
	
	given()
	
	.when()
	.delete("http://localhost:3000/students/EZPOgCmWDA4")
	.then()
	.log().all()
	.statusCode(200);
	
	
	
	}
	

}
