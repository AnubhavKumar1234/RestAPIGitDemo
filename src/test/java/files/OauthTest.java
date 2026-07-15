package files;

import org.testng.annotations.Test;

import Pojo.Api;
import Pojo.GetCourse;
import Pojo.WebAutomation;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import junit.framework.Assert;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OauthTest 
{
   
   public static void main(String[] args)
   {
	   String[] courseTitles= {"Selenium Webdriver Java","Cypress","Protractor"};
	  String response=given().
	   formParam("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
	   .formParam("client_secret","erZOWM9g3UtwNRj340YYaK_W")
	   .formParam("grant_type","client_credentials")
	   .formParam("scope","trust")
	   .when().log().all()
	   .post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();
	  System.out.println(response);
	  
	 JsonPath js = ReUsableMethods.rawToJson(response);
	 String access_tkn = js.get("access_token");
	 System.out.println(access_tkn);
	 
	  GetCourse gc = given().
	 queryParam("access_token", access_tkn)
	 .when().log().all()
	 .get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourse.class);
	 System.out.println(gc.getLinkedIn());
	 System.out.println(gc.getInstructor());
	 String ctitle = gc.getCourses().getApi().get(1).getCourseTitle();
	 System.out.println(gc.getExpertise());
	 System.out.println(ctitle);
	 
	 List<Api> apiCourses = gc.getCourses().getApi();
	 for(int i=0;i<apiCourses.size();i++)
	 {
		 if(apiCourses.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing"))
		 {
			 System.out.println(apiCourses.get(i).getPrice());
		 }
	 }
	 ArrayList<String> a=new ArrayList();
	 List<WebAutomation> webAutomCourses = gc.getCourses().getWebAutomation();
	 
	 for(int i=0;i<webAutomCourses.size();i++)
	 {
			 a.add(webAutomCourses.get(i).getCourseTitle());
	 }
	 List<String> expexctedList = Arrays.asList(courseTitles);
	 Assert.assertTrue(a.equals(expexctedList));
   }
}
