package page;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.awt.Desktop.Action;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Home {

	WebDriver driver;
	
	public Home(WebDriver driver) {
		this.driver=driver;
	PageFactory.initElements(driver,this);
	}
	
	@FindBy(linkText = "Login") private WebElement loginbtn;
	@FindBy(xpath = "//*[@Id=\"CustomerEmail\"]") private WebElement loginField;
	@FindBy(xpath = "//*[@Id=\"CustomerPassword\"]") private WebElement passwordfield;
	@FindBy(linkText  ="Collections")private WebElement collections;
	@FindBy(linkText = "All Perfume Products") private WebElement firstproduct;
	@FindBy(xpath="//*[@id=\"GNIp_g0Z0O/themes/prestige/main__0__liquid-44542c11-43ea-bc7c-a234-2cba3e17fc97\"]/div/div[2]/div/div[2]/div/div/div[1]/div/button")private WebElement dropdown;
	@FindBy(xpath="//button[@aria-label=\"Add to cart\"]") private WebElement addtocart;
	@FindBy(linkText ="Yearly Sample Subscription")private WebElement yearlrysample;
	@FindBy(xpath = "//*[@value=\"Sign In\"]")private WebElement signin;
	
	public Home verifyTittle() {
		
		String expected = "Best Body Perfume Brand for Men and Women Online in India-HouseofEM5";
		String actual = driver.getTitle();
		assertEquals(actual,expected);
		return this;
		
	}
	
	public Home clickLogin() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2000));
		wait.until(ExpectedConditions.elementToBeClickable(loginbtn)).click();
		
		return this;
		
	}
	
	public Home enteremail() {
		loginField.sendKeys("Demouserbot07@gmail.com");
		return this;
	}
	
	public Home enterpassword() {
		passwordfield.sendKeys("123123");
		return this;
	}
public Home clicksign() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2000));
		wait.until(ExpectedConditions.elementToBeClickable(signin)).click();
		
		return this;
		
	}
	
	
	public Home isloginSuccesfull() {
		String expectedurl= "https://www.houseofem5.com/account/login";
		String currenturl=driver.getCurrentUrl();
		assertEquals(expectedurl, currenturl);
		return this;
	}
	public Home movetocollectionsandclick() {
		Actions action= new Actions(driver);
		action.moveToElement(collections).perform();
		firstproduct.click();
		return this;
	}
	public Home sort() {
		Select pricedescending=new Select(dropdown);
		pricedescending.selectByContainsVisibleText("Price descending");
		return this;
	}
	
	public Home clickyearlysample() {
		Actions action= new Actions(driver);
		action.moveToElement(collections).perform();
		yearlrysample.click();
		return this;
	}
	public void clickonaddtocartinarrival() throws IOException {
		addtocart.click();
	}
	public void clickonaddtocart() throws IOException {
		addtocart.click();
		File file=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(file, new File("C:\\Users\\aruna\\Downloads\\screenshotsep.png"));
	}
	}
	
	
	

