package demo1;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import  io.restassured.response.Response;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;

import static io.restassured.RestAssured.*;

public class extract2 {

	@Test
	public void extractt() {
		File jsondata = new File ("src/test/resources/postbodyy.json");
		String idd = 
		baseURI = "https://petstore.swagger.io";
		given()
		.accept(ContentType.JSON)
		.contentType("application/json")
		.body(jsondata)
		.when()
		.post("/v2/pet")
		.then()
		.extract()
		.path("id", idd);
		System.out.println("te extraxted value is "+idd);
				
	}
}
