package files;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;

import java.util.*;

import Pojo.AddPlace;
import Pojo.Location;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecBuilderTest {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		RestAssured.baseURI="https://rahulshettyacademy.com";
		AddPlace p=new AddPlace();
		p.setAccuracy(60);
		p.setAddress("America");
		p.setLanguage("French");
		p.setName("Frontline house");
		p.setPhone_number("+91 8796799856");
		p.setWebsite("https://rahulshettyacademy.com");
		
		List<String> myList=new ArrayList<String>();
		myList.add("shoe-park");
		myList.add("shop");
		p.setTypes(myList);
		Location l=new Location();
		l.setLat(-34.345654);
		l.setLng(44.234789);
		p.setLocation(l);
		
		RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addQueryParam("key","qaclick123")
		.setContentType(ContentType.JSON).build();
		
		  ResponseSpecification resspec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		
		   RequestSpecification res = given().spec(req)
			.body(p);
		   
		    Response response = res.when().post("/maps/api/place/add/json")
			.then().spec(resspec).extract().response();
		  System.out.println(response.asString());
			
	}

}
