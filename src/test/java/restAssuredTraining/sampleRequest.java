package restAssuredTraining;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;

public class sampleRequest {

    String ID;   // ✅ ID should be String

    // ✅ 1. GET PRODUCTS (API with key)
    @Test(priority = 1)
    public void getProducts() {

        given()
            .header("x-api-key", "pub_dc5b63211aaa14505b9b5ae91170e39a1441633b2e0033bc61d9c585d92160c9")
            .queryParam("project_id", 26002)
            .log().all()

        .when()
            .get("https://reqres.in/api/collections/products/records")

        .then()
            .statusCode(200)
            .body("meta.total", greaterThan(0))   // ✅ validation added
            .log().all();
    }

    // ✅ 2. CREATE USER (NO API KEY)
    @Test(priority = 2)
    public void createUser() {

        HashMap<String, Object> data = new HashMap<>();
        data.put("name", "juned");
        data.put("job", "engineer");

        ID = given()
        		.header("x-api-key", "pub_dc5b63211aaa14505b9b5ae91170e39a1441633b2e0033bc61d9c585d92160c9")
                .queryParam("project_id", 26002)
                .log().all()

            .when()
                .post("https://reqres.in/api/users")

            .then()
                .statusCode(201)
                .log().all()
                .extract()
                .jsonPath()
                .getString("id");   // ✅ correct

        System.out.println("Created User ID: " + ID);
    }

    // ✅ 3. UPDATE USER
    @Test(priority = 3)
    public void updateUser() {

        HashMap<String, Object> data = new HashMap<>();
        data.put("name", "juned updated");
        data.put("job", "manager");

        given()
        .header("x-api-key", "pub_dc5b63211aaa14505b9b5ae91170e39a1441633b2e0033bc61d9c585d92160c9")
        .queryParam("project_id", 26002)
        .log().all()

        .when()
            .put("https://reqres.in/api/users/" + ID)   // ✅ correct URL

        .then()
            .statusCode(200)
            .log().all();
    }

    // ✅ 4. DELETE USER
    @Test(priority = 4)
    public void deleteUser() {

    	  given()
          .header("x-api-key", "pub_dc5b63211aaa14505b9b5ae91170e39a1441633b2e0033bc61d9c585d92160c9")
          .queryParam("project_id", 26002)
          .log().all()

        .when()
            .delete("https://reqres.in/api/users/" + ID)

        .then()
            .statusCode(204)   // ✅ correct for delete
            .log().all();

        System.out.println("Deleted User ID: " + ID);
    }
}      