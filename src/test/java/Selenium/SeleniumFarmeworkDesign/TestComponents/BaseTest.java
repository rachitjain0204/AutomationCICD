package Selenium.SeleniumFarmeworkDesign.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Selenium.SeleniumFrameworkDesign.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	public WebDriver driver;
	public LandingPage landingPage;
	public WebDriver initializeDriver() throws IOException {
		
		//properties class
		Properties prop = new Properties();
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\Selenium\\SeleniumFrameworkDesign\\Resources\\GlobalData.properties");		
		prop.load(fis);
		String browserName=System.getProperty("browser")!=null ? System.getProperty("browser") : prop.getProperty("browser");
		//String browserName=prop.getProperty("browser");
		if(browserName.contains("chrome")) {
			ChromeOptions options=new ChromeOptions();			
			WebDriverManager.chromedriver().setup();
			if(browserName.contains("headless")) {
				options.addArguments("headless");	
			}
			driver=new ChromeDriver(options);
			driver.manage().window().setSize(new Dimension(1440,900));
			}
		else if(browserName.contains("firefox")) {
			//firefox
			FirefoxOptions options=new FirefoxOptions();
			WebDriverManager.firefoxdriver().setup();
			if(browserName.contains("headless")) {
				options.addArguments("headless");	
			}
			driver=new FirefoxDriver(options);
			driver.manage().window().setSize(new Dimension(1440,900));
		}
//		----------Extra Rough can be Delete-----------
//		else if(browserName.contains("chrome")){
//			ChromeOptions options=new ChromeOptions();
//			WebDriverManager.chromedriver().setup();
//			if(browserName.contains("headless")) {
//				options.addArguments("headless");
//			}
//		}
		else if(browserName.contains("edge")) {
			//edge
//				edgeOptions options=new edgeOptions();			
//				WebDriverManager.edgedriver().setup();
//				if(browserName.contains("headless")) {
//					options.addArguments("headless");	
//				}
//				driver=new edgeDriver(options);
				driver.manage().window().setSize(new Dimension(1440,900));
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
		
	}
	
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {
		//read json to string
		String jsonContent= FileUtils.readFileToString(new File(filePath),StandardCharsets.UTF_8);
		//convert string to hashmap jackson Databind
				
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String,String>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){
		});
		return data;
	
	}
	
//	----------Extra Rough can be Delete-----------
//	public List<HashMap<String, String>> getJsonDataMap (String filePath) throws IOException{
//		String jsonContent = FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);
//		ObjectMapper mapper= new ObjectMapper() ;
//		List<HashMap<String, String>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){
//			
//		}); return data;
//	}
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File file=new File(System.getProperty("user.dir")+"//reports//"+testCaseName+".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir")+"//reports//"+testCaseName+".png";
	}
	
	@BeforeMethod(alwaysRun=true)
	public LandingPage launchApplication() throws  IOException {  
		driver=initializeDriver();
		landingPage=new LandingPage(driver);
		landingPage.goTo();
		return landingPage;
	}
	
	@AfterMethod(alwaysRun=true)
	public void tearDown() {
		driver.close();
	}

}


//C:\Program Files\Jenkins>java -jar jenkins.war -httpPort=8080