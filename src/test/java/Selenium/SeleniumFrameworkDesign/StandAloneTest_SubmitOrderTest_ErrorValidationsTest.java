package Selenium.SeleniumFrameworkDesign;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Selenium.SeleniumFarmeworkDesign.TestComponents.BaseTest;
import Selenium.SeleniumFrameworkDesign.pageobjects.CartPage;
import Selenium.SeleniumFrameworkDesign.pageobjects.CheckoutPage;
import Selenium.SeleniumFrameworkDesign.pageobjects.ConfirmationPage;
import Selenium.SeleniumFrameworkDesign.pageobjects.ProductCatalogue;
import Selenium.SeleniumFarmeworkDesign.TestComponents.Retry;

public class StandAloneTest_SubmitOrderTest_ErrorValidationsTest extends BaseTest {

	@Test(groups= {"ErrorHandling"}, retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException, InterruptedException {
		
		String productName="ZARA COAT 3";
		landingPage.loginApplication("xyzabc12345@gmail.com", "xyz12345");
		Assert.assertEquals("Incorrect email or passwor.", landingPage.getErrorMessage());
	}
	
	
	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException {
		
		String productName="ZARA COAT 3";
		ProductCatalogue productCatalogue=landingPage.loginApplication("demo2demo@gmail.com", "Demo212345");
		List<WebElement>products=productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage=productCatalogue.goToCartPage();
		Boolean match=cartPage.VerifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
	}	

}


//C:\Program Files\Jenkins>java -jar jenkins.war -httpPort=9090   on cmd to start jenkins
//localhost:9090/rachit  search on chrome