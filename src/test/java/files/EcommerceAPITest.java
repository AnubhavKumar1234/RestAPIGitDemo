package files;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import Pojo.LoginRequest;
import Pojo.LoginResponse;
import Pojo.OrderDetails;
import Pojo.Orders;

public class EcommerceAPITest {

	public static void main(String[] args) 
	{
         RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
         .setContentType(ContentType.JSON).build();
         LoginRequest lr=new LoginRequest();
         lr.setUserEmail("mclaren@gmail.com");
         lr.setUserPassword("Karan@8888");
         
         RequestSpecification reqLogin = given().log().all().spec(req).body(lr);
         LoginResponse res = reqLogin.when().post("api/ecom/auth/login").then().log().all().extract().response().as(LoginResponse.class);
         System.out.println(res.getToken());
         String token = res.getToken();
         String userid = res.getUserId();
         System.out.println(res.getUserId());
         
         //Add Product
         RequestSpecification addProductBasereq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                 .addHeader("authorization",token).build();
         
         RequestSpecification reqAddProduct = given().log().all().spec(addProductBasereq)
         .param("productName","River_scene")
         .param("productAddedBy", userid)
         .param("productCategory","Travel")
         .param("productSubCategory","Boating")
         .param("productPrice",13000)
         .param("productDescription","Bagheera")
         .param("productFor","Everyone")
         .multiPart("productImage",new File("C:/Users/anubhav.singh/Postman/files/river.png"));
         
         String addProductResponse = reqAddProduct.when().post("api/ecom/product/add-product").then().log().all().extract().response().asString();
         
         JsonPath jsAddpdtRes = ReUsableMethods.rawToJson(addProductResponse);
         String pdctId = jsAddpdtRes.get("productId");
         
         //Create Order
         RequestSpecification createOrderBasereq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                 .addHeader("authorization",token).setContentType(ContentType.JSON).build();
         
         OrderDetails ordrdetails=new OrderDetails();
         ordrdetails.setCountry("India");
         ordrdetails.setProductOrderedId(pdctId);
         List<OrderDetails> ordrdetailsList=new ArrayList<OrderDetails>();
         ordrdetailsList.add(ordrdetails);
         
         Orders ordrs=new Orders();
         ordrs.setOrders(ordrdetailsList);
         RequestSpecification createOrderReq = given().log().all().spec(createOrderBasereq).body(ordrs);
         
         String responseAddOrder = createOrderReq.when().post("api/ecom/order/create-order").then().log().all().extract().response().asString();
         
         System.out.println(responseAddOrder);
         
         //Delete Product
         RequestSpecification deleteProductBasereq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                 .addHeader("authorization",token).setContentType(ContentType.JSON).build();
         
         RequestSpecification deleteProdreq = given().log().all().spec(deleteProductBasereq).pathParam("productId",pdctId);
         String deleteProdctResponse = deleteProdreq.when().delete("https://rahulshettyacademy.com/api/ecom/product/delete-product/{productId}").then().log().all().extract().response().asString();
         System.out.println(deleteProdctResponse);
         
	}

}
