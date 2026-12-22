package com.pom_classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Products {
	public Products (WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	@FindBy(id="add-to-cart-sauce-labs-backpack")
	private WebElement addToCart;
	@FindBy(xpath="//a[@role=\"button\" and @data-test=\"shopping-cart-link\"]")
	private WebElement cart;
	
	public WebElement getAddToCart() {
		return addToCart;
	}
	public WebElement getCart() {
		return cart;
	}
	
	

}
