package stepDefs;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.TestBase;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CheckoutCompletePage;
import pages.CheckoutOverviewPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductListPage;

public class PlaceOrderStepDef {
	WebDriver driver;
	LoginPage loginPage;
	ProductListPage listPage;
	CheckoutPage cartPage;
	CheckoutOverviewPage overviewPage;
	CheckoutCompletePage completePage;
	//Background: Login process
	
	public PlaceOrderStepDef(){
		driver=TestBase.getDriver();
		loginPage= new LoginPage(driver);
		listPage= new ProductListPage(driver);
		cartPage = new CheckoutPage(driver);
		overviewPage = new CheckoutOverviewPage(driver);
		completePage = new CheckoutCompletePage(driver);
		
	}
	
	@Given("User is on login Page")
	public void user_is_on_login_page() {
		TestBase.openURL("https://www.saucedemo.com/");
	    
	}
	@When("User enters {string} and {string}")
	public void user_enters_and(String strUser, String strPwd) {
		loginPage.loginIntoApp(strUser, strPwd);
	}
	
	@Then("User should be on Home page")
	public void user_should_be_on_home_page() {
		Assert.assertTrue(listPage.isHeaderDisp(),"Products-Header not displayed");
	    
	}
	
	//Add an Item
	
	@When("User add item to cart")
	public void user_add_item_to_cart() {
		listPage.addItems("Sauce Labs Backpack", "Sauce Labs Bolt T-Shirt");
		listPage.cartPage();
		
	    
	}
	@Then("Item must be added")
	public void item_must_be_added() {
		Assert.assertTrue(listPage.isHeaderDisp(),"Products-Header not displayed");
		Assert.assertTrue(cartPage.isItemAdded());
		cartPage.checkoutPage();
	  	}

	
	//Delete an item
	
		@When("User delete an item")
		public void user_delete_an_item() {
			listPage.cartPage();
		    cartPage.removeItem("Sauce Labs Backpack");
		    
		}
		@When("Should delete item from cart")
		public void should_delete_item_from_cart() {
			
			Assert.assertTrue(cartPage.isItemAdded());
		}
		
	//Cart Checkout
	
	@When("User do checkout")
	public void user_do_checkout() {
		listPage.cartPage();
		cartPage.navigatetoCheckout();
	}
	@Then("Should navigate to Checkout page")
	public void should_navigate_to_checkout_page() {
		cartPage.inputUserData("Rajalakshmi", "P", "600110");
		cartPage.continueCheckout();
   		overviewPage.finishAction();
   		
   	   	Assert.assertTrue(completePage.verifyTitle(),"Checkout: Complete!");
   	   	Assert.assertTrue(completePage.verifyMsg(),"Thank you for your order!");
   	   	completePage.backToHome();
   	   	Assert.assertTrue(listPage.isHeaderDisp(),"Products");
   	   	System.out.println("Success!!!");
   	   	}
	}


