package demo1;

import io.restassured.http.ContentType;
import  io.restassured.response.Response;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class get {
	@Test
	public void get() {
		given()
		.headers("x-api-key","reqres_ff5b43d2d4fb40f3abd1ca8a4034f969")
		.when()
		.get("https://reqres.in/api/users/2")
		.then()
		.statusCode(200)
		.body("data.id", equalTo(2))
		.body("data.first_name", equalTo("Janet"))
		.log().all();
		
	}

}
