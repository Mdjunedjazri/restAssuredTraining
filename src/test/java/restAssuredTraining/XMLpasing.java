package restAssuredTraining;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

public class XMLpasing {
	
	
	
	//Approach 1
	
//	@Test()
	 void xmlparcing()
	 {
		given()
		
		.when()
			.get("https://www.w3schools.com/xml/cd_catalog.xml")
			
		.then()
			.statusCode(200)
			.header("content-type", "text/xml")
			.body("CATALOG.CD.TITLE[0]", equalTo("Empire Burlesque"));
		
		

		//approach 2	
		
		
	 }
	
	//@Test()
	
	void xmlParching()
	{
		
	
Response res=	
	given()
	
	
	.when()
	.get("https://www.w3schools.com/xml/cd_catalog.xml");
	
	Assert.assertEquals(res.getStatusCode(), 200);
	Assert.assertEquals(res.header("content-type"),"text/xml");
	String page=res.xmlPath().get("CATALOG.CD.TITLE[0]").toString();
	Assert.assertEquals(page, "Empire Burlesque");
	String artist=res.xmlPath().get("CATALOG.CD.ARTIST[0]").toString();
	Assert.assertEquals(artist, "Bob Dylan");
	}
	
	
	
	// Approach 3 using xml path object
	
	@Test()
	
	void XMLobject() {
		
		Response res =
		given()
		
		.when()
		.get("https://www.w3schools.com/xml/cd_catalog.xml");
		
		XmlPath 	xmlobj =new XmlPath(res.asString());
		
		//verify the number of users
		List<String>titles =xmlobj.getList("CATALOG.CD.TITLE");
		Assert.assertEquals(titles.size(), 26);
		
		
		// verify traveler name is present 
		
		List<String>artist=xmlobj.getList("CATALOG.CD.ARTIST");
		boolean status=false;
		for(String artname:artist)
		{System.out.println(artname);
			if (artname.equals("Gary Moore"))
			{
				status=true;
				break;
				
			}
		}
	}
	
}
