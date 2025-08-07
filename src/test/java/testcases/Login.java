package testcases;

import static utility.Report.report;
import static utility.Report.test;

import org.junit.Assert;
import org.openqa.selenium.interactions.Actions;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import core.Hook;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login extends Hook
{
public static boolean f = false;
public static boolean login = false;

	@Given("i open {string} with url {string} i intialize report {string} for test {string}")
	public void i_open_chrome_with_url_i_intialize_report_for_test(String browser, String url, String ereport,String testno) 
	{
		
		beforeTest(browser,url,ereport,testno);
		
		test = report.createTest("Userid test");
	}
	@When("i click signin")
	public void i_click_signin() 
	{
	   signin.click();
	}
	@When("enter valid userid {string}")
	public void enter_valid_userid(String email) 
	{
		userid.sendKeys(email); 
	}
	@When("click continue button")
	public void click_continue_button() 
	{
		ctnbtn.click();
	}
	@Then("validate userid and password should be displayed")
	public void validate_userid_and_password_should_be_displayed() 
	{
		try {
			String m =  err1.getText(); // if error message not come -> xpath will give error
			System.out.println(m);
			org.junit.Assert.fail("error showing when uid is correct");
			
			
			
			test.log(Status.FAIL, MarkupHelper.createLabel("error showing when uid is correct", ExtentColor.RED));
			
			      }
			      catch(Exception e)
			      {
			    	  // when error message not displayed
			    	  f = true;
			    	  System.out.println("uid is correct....."+f);
			    	  test.log(Status.PASS, MarkupHelper.createLabel("uid is correct", ExtentColor.GREEN));
			   
			      }

	}

	@Then("one way line railway {string} so go there {string}")
	public void one_way_line_railway_so_go_there(String x, String y) 
	{
	    System.out.println("x"+x+" y "+y);
	}

	@When("i enter password {string}")
	public void i_enter_password(String pwd) 
	{
		System.out.println("password test called "+f);
		
		if(f == true)
		{
		test = report.createTest("Password test");
		 // Thread.sleep(6000);
		  Actions a = new Actions(driver);
		  
		  a.moveToElement(password).click().sendKeys(pwd).build().perform();
		  
		  //password.sendKeys("RMinfotech12#&&");  // right
		  submit.click();
		}
		else
		{
			Assert.fail("user id is invaliod..");
		}
	}
	@Then("validate password")
	public void validate_password() 
	{
		
		try {
			  err2.getText();
			 // Assert.fail("error showing when password is correct");
			 test.log(Status.FAIL, MarkupHelper.createLabel("error showing when password is correct", ExtentColor.RED));
				
			     }
			     catch(Exception e)
			     {
			    	 // when password is right..
			    	 test.log(Status.PASS, MarkupHelper.createLabel("password is correct", ExtentColor.GREEN));
			    login = true;
			     }  
	}

}
