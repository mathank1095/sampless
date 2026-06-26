package demo1;

import org.testng.annotations.Test;

//import static io.restassured.RestAssured.given;
//import static io.restassured.RestAssured.when;
//import static io.restassured.RestAssured.then;

import io.restassured.http.ContentType;
import  io.restassured.response.Response;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
public class examples {

//@Test
//public void test() {
//	Response response = RestAssured.get("https://petstore.swagger.io/v2/pet/findByStatus?status=sold");
//	System.out.println(response.statusCode());
//	System.out.println(response.asPrettyString());
//}

@Test
public void test3() {
	given()
		.accept(ContentType.JSON)
		.header("x-api-key","reqres_ff5b43d2d4fb40f3abd1ca8a4034f969")
	.when()
		.get("https://reqres.in/api/users?page=2")
	.then()
		.statusCode(200)
		.body("data[2].id", equalTo(9))
		.log().all();
}
}
