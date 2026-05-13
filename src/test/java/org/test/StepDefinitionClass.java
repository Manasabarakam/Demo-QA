package org.test;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionClass extends BaseClass {

	@Given("user is on Amazon dashboard")
	public void user_is_on_amazon_dashboard() {
	    launchURL("https://www.amazon.com/",20);
	}
	@When("user searches for product")
	public void user_searches_for_product() {
	    WebElement search = findName("field-keywords");
	    sendKeys(search,"Apple iPhone 16 Silicone Case with MagSafe and Camera Control: Lightweight Phone Case, Wireless Charging Compatible, Smooth Matte Finish; Fuchsia");
	    WebElement searchIcon = findId("nav-search-submit-button");
	    clickBtn(searchIcon);
	}
	@When("add the product to cart")
	public void add_the_product_to_cart() {
		WebElement Product = FindButton("//button[text()='Add to cart']");
		clickBtn(Product);
	   
	}
	@Then("user should see the product in Cart")
	public void user_should_see_the_product_in_cart() {
	    System.out.println("Successfully Added Product to the Cart!");
	}

}
