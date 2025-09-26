package stepdefinion;

import org.junit.Assert;

import io.cucumber.java.en.*;
import pages.HomePage;
import pages.LoginPage;
import utils.DriverFactory;

public class LoginSteps {
	LoginPage loginpage=new LoginPage(DriverFactory.getDriver());
	HomePage homepage=new HomePage(DriverFactory.getDriver());
	
	
	@Given("I launch the browser")
	public void i_launch_the_browser() {
	 DriverFactory.getDriver();   
	}

	@Given("I navigate to  {string}")
	public void i_navigate_to(String url) {
		DriverFactory.getDriver().get(url);  
	}

	@When("I enter username {string} and password {string}")
	public void i_enter_username_and_password(String username, String password) {
	    loginpage.enterUsername(username);
	    loginpage.enterPassword(password);
	    
	}

	@When("I click login button")
	public void i_click_login_button() {
	    loginpage.clickLogin();
	}

	@Then("I should see the home page")
	public void i_should_see_the_home_page() {
	   homepage.isHomePageDisplayed();
	}

	@Then("I should see the {string}")
	public void i_should_see_the(String result) {
	    if(result.equalsIgnoreCase("home page"))
	    {
	    	Assert.assertTrue(homepage.isHomePageDisplayed());
	    }else {
	    	Assert.assertTrue(loginpage.getErrorMessage().contains("epic sadface"));
	    }
	    
	}




}
