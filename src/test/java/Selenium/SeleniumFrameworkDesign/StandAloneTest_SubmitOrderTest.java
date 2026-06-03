package Selenium.SeleniumFrameworkDesign;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Selenium.SeleniumFarmeworkDesign.TestComponents.BaseTest;
import Selenium.SeleniumFrameworkDesign.pageobjects.CartPage;
import Selenium.SeleniumFrameworkDesign.pageobjects.CheckoutPage;
import Selenium.SeleniumFrameworkDesign.pageobjects.ConfirmationPage;
import Selenium.SeleniumFrameworkDesign.pageobjects.OrderPage;
import Selenium.SeleniumFrameworkDesign.pageobjects.ProductCatalogue;

public class StandAloneTest_SubmitOrderTest extends BaseTest {
	String productName="ZARA COAT 3";

	@Test(dataProvider="getData",groups= {"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException {
		
		
		ProductCatalogue productCatalogue=landingPage.loginApplication(input.get("email"), input.get("password"));
		List<WebElement>products=productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage=productCatalogue.goToCartPage();
		Boolean match=cartPage.VerifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage=cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage=checkoutPage.submitOrder();
		String confirmMessage=confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
	}
	
	//To verify ZARA COAT 3 is displaying in orders page
	@Test(dependsOnMethods= {"submitOrder"})
	public void OrderHistoryTest() {
		ProductCatalogue productCatalogue=landingPage.loginApplication("xyzabc12345@gmail.com", "Xyz12345");
		OrderPage orderPage=productCatalogue.goToOrdersPage();
		orderPage.VerifyOrderDisplay(productName);
		Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
	}
	
	@DataProvider
	public Object[][] getData() throws IOException {
//		HashMap<String,String> map=new HashMap<String,String>();
//		map.put("email", "xyzabc12345@gmail.com");
//		map.put("password", "Xyz12345");
//		map.put("product", "ZARA COAT 3");
//		
//		HashMap<String,String> map1=new HashMap<String,String>();
//		map1.put("email", "demo2demo@gmail.com");
//		map1.put("password", "Demo212345");
//		map1.put("product", "ADIDAS ORIGINAL");
		List<HashMap<String,String>> data=getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\Selenium\\SeleniumFrameworkDesign\\Data\\PurchaseOrder.json");
		
		return new Object[][] {{data.get(0)}, {data.get(1)}};
	}
	
//	@DataProvider
//	public Object[][] getData(){
//		return new Object[][] {{"xyzabc12345@gmail.com","Xyz12345","ZARA COAT 3"}, {"demo2demo@gmail.com","Demo212345","ADIDAS ORIGINAL"}}
//	}

}






