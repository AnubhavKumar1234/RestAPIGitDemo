package Rest_Api_Automation_Project.Rest_Api_Automation_Project;

import files.Payload;
import io.restassured.path.json.JsonPath;

public class ComplexJsonParse 
{
  public static void main(String[] args)
  {
	  JsonPath js=new JsonPath(Payload.coursePrice());
	  
	 int  count=js.getInt("courses.size()");
	 System.out.println(count);
	 
	 //print purchase amount
	int totalamount=js.getInt("dashboard.purchaseAmount");
	System.out.println(totalamount);
	
	//First course title
	
	String firstcoursetitle=js.get("courses[0].title");
	System.out.println(firstcoursetitle);
	
	//print all course titles and their respective prices
	
	for(int i=0 ;i<count;i++)
	{
		String courseTitle=js.get("courses["+i+"].title");
		int coursePrice=js.getInt("courses["+i+"].price");
		System.out.println(courseTitle);
		System.out.println(coursePrice);
	}
	System.out.println("print no. of copies sold by RPA course");
	for(int i=0 ;i<count;i++)
	{
		String courseTitle=js.get("courses["+i+"].title");
		if(courseTitle.endsWith("RPA"))
		{
			int copiescount=js.get("courses["+i+"].copies");
			System.out.println(copiescount);
			break;
		}
	}
		int totalcoursePrice=0;
	// Verify if sum of all course prices matches with the purchase amount
		for(int i=0 ;i<count;i++)
		{
		
			 totalcoursePrice=totalcoursePrice+js.getInt("courses["+i+"].price");
			
		}
		System.out.println("Total calculated = " + totalcoursePrice);
		System.out.println("Purchase amount = " + totalamount);
			if(totalcoursePrice!=totalamount)
			   {
				   System.out.println("All course prices "+totalcoursePrice+" not matching with purchase amount "+totalamount+"");
			   }
			
	
			
	}
  }

