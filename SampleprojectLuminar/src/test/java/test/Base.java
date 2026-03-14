package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class Base {

public static WebDriver driver;


@BeforeMethod

public void setup() {
	
	driver= new ChromeDriver();
	driver.get("https://www.houseofem5.com/");
	driver.manage().window().maximize();
}


}
