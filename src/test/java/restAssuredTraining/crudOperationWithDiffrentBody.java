package restAssuredTraining;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import io.restassured.http.Header;

public class crudOperationWithDiffrentBody {
	
	//post body with hashmap 
	
	//@Test(priority=1)
    public void postWithNumericId() {
        // 1. Generate a unique numeric ID using Java
        // This takes the last 6 digits of the current timestamp to keep it short
        String numericId = String.valueOf(System.currentTimeMillis()).substring(7); 
        
        HashMap<String, Object> data = new HashMap<>();
        data.put("id", numericId); // Pass the numeric ID explicitly!
        data.put("name", "juned");
        data.put("location", "India");
        data.put("phone", "123456");
        String course[] = {"java","Python"};
        data.put("courses", course);
        
      
        given()
            .contentType("application/json")
            .body(data)
        .when()
            .post("http://localhost:3000/students")
        .then()
            .statusCode(201)
            .log().body();
  
        
        given()
        .when()
            .delete("http://localhost:3000/students/nKr0xTUtYKE" )
        .then()
            .statusCode(200);
    }
	
	 // Using Org.json
    //@Test()
	void jsonBody()
	{
		JSONObject data = new JSONObject ();
		data.put("name","jazri");
		data.put("lacation", "Mandya");
		data.put("phone", "123456");
		String  cources[]= {"Manual","Automation"};
		data.put("coures", cources);
		
		given()
		.contentType("Application/json")
		.body(data.toString())
		.when()
		.post("http://localhost:3000/students")
		
		.then()
		.statusCode(201)
		.body("name", equalTo("jazri"))
		.body("lacation", equalTo("Mandya"))
		.body("phone", equalTo("123456"))
		//.body("coures", equalTo("java, Automation"))
		//.header("content-type","Application/json")
		.log().all();
	}
	
	
	// Using POJO
	
	//@Test()
	
	void pojo()
	{
		POJO data =new POJO();
		data.setName("jazri");
		data.setLocation("mandya");
		data.setPhoneNUmber("123456");
		String coures[]= {"C","C++"};
		data.setCources(coures);
		
		given()
		.contentType("application/json")
		.body(data)
		
		.when()
		.post("http://localhost:3000/students")
		
		.then()
		.statusCode(201)
		.body("name", equalTo("jazri"))
		.body("location", equalTo("mandya"))
		.body("phoneNUmber", equalTo("123456"));
		
		
		given()
		.when()
		.delete("http://localhost:3000/students/yr8knQkedPk")
		.then()
		.statusCode(200);
		
	}
	
	
	//using External file
	@Test()
	
	void ExternalFile() throws FileNotFoundException
	{
		File f = new File(".\\data.json");
		
		FileReader fr= new FileReader(f);
		
		JSONTokener jt = new JSONTokener(fr);
		JSONObject data =new JSONObject(jt);
		
		given()
		.contentType("application/json")
		.body(data.toString())
		
		.then()
		.statusCode(201)
		.body("name", equalTo("jazri"))
		.body("location", equalTo("mandya"))
		.body("phoneNUmber", equalTo("123456"));
		
		
		given()
		.when()
		.delete("http://localhost:3000/students/yr8knQkedPk")
		.then()
		.statusCode(200);
		
	}
	
}


