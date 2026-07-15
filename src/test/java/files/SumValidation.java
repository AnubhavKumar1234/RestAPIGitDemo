package files;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

public class SumValidation 
{
	@Test
	 public void sumOfCourses()
	 {
		JsonPath js=new JsonPath(Payload.coursePrice());
		  
		 int  count=js.getInt("courses.size()");
		 System.out.println(count);
		 int price=0;
		 int copies=0;
		 int amount=0;
		 //print purchase amount
			int totalpurchaseamount=js.getInt("dashboard.purchaseAmount");
			System.out.println(totalpurchaseamount);
			// Verify if sum of all course prices matches with the purchase amount
				for(int i=0 ;i<count;i++)
				{
				
					 price=js.getInt("courses["+i+"].price");
					 copies=js.getInt("courses["+i+"].copies");
					 amount=amount+price*copies;
					 System.out.println(amount);
					
				}
				System.out.println("Total calculated = " + amount);
				System.out.println("Purchase amount = " + totalpurchaseamount);
					if(amount==totalpurchaseamount)
					   {
						   System.out.println("All course prices "+amount+" matches with purchase amount "+totalpurchaseamount+"");
					   }
	 }

}
