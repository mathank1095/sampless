package demo1;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import  io.restassured.response.Response;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;

public class extract {

	@Test
	public void extractvalue() {
		baseURI = "https://jsonplaceholder.typicode.com/";
				String var1 = 		
		given()
		.when()
		.get("/users/2")
		.then()
		.statusCode(200)
		.extract()
		.path("username");
		System.out.println("the extracted value is" + var1);
		
		given()
		.queryParam("username", var1)
		
	}
}
