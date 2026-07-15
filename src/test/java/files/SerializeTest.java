package files;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;

import java.util.*;

import Pojo.AddPlace;
import Pojo.Location;
import io.restassured.RestAssured;

public class SerializeTest {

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
		
		   String res = given()
			.queryParam("key","qaclick123").body(p)
			.when().post("/maps/api/place/add/json")
			.then().assertThat().statusCode(200).extract().response().asString();
		  System.out.println(res);
			
	}

}
