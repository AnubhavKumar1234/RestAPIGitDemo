package Rest_Api_Automation_Project.Rest_Api_Automation_Project;


import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import junit.framework.Assert;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import files.Payload;
import files.ReUsableMethods;

public class Basics {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
       // Validate if Add Place API is working as expected
		// AddPlace and UpdatePlace with a new Address > GetPlace to Validate if new Address is present in response
		RestAssured.baseURI="https://rahulshettyacademy.com";
	  String response=given().log().all()
		.queryParam("key","qaclick123").header("Content-Type","application/json")
		.body(new String(Files.readAllBytes(Paths.get("C:\\Users\\anubhav.singh\\Downloads\\addPlace.json"))))
		 .when().post("/maps/api/place/add/json")
		 .then()
		 .assertThat()
		 .statusCode(200)
		 .body("scope",equalTo("APP"))
		 .header("Server","Apache/2.4.52 (Ubuntu)").extract().response().asString();
		
		
		System.out.println(response);
		
		JsonPath js=new JsonPath(response); //for parsing json
		String placeId=js.getString("place_id");
		System.out.println(placeId);
		
		//UpdatePlace
		
		String newAddress="Summer walk, Africa";
		given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json")
		.body("{\r\n"
				+ "\"place_id\":\""+placeId+"\",\r\n"
				+ "\"address\":\""+newAddress+"\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}")
		.when().put("maps/api/place/update/json")
		.then().assertThat().log().all().statusCode(200)
		.body("msg",equalTo("Address successfully updated"));
		
		//GetPlace
		
		String  getPlaceResponse=given().log().all().queryParam("key","qaclick123")
		.queryParam("place_id", placeId)
		.when().get("maps/api/place/get/json")
		.then().assertThat().log().all().statusCode(200).extract().response().asString();
		
		JsonPath js1=ReUsableMethods.rawToJson(getPlaceResponse);
		String actualAddress = js1.getString("address");
		System.out.println(actualAddress);
		Assert.assertEquals(actualAddress,newAddress);
		
	}

}
