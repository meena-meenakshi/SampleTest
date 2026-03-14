package test;

import java.io.IOException;

import org.testng.annotations.Test;

import page.Home;

public class PageTest extends Base {
@Test
	public void tests() throws IOException {
		Home ob= new Home(driver);
		ob.verifyTittle();
		ob.clickLogin();
		ob.enteremail();
		ob.enterpassword();
		ob.clicksign();
		ob.isloginSuccesfull();
		ob.movetocollectionsandclick();
		ob.sort();
		ob.clickonaddtocartinarrival();
		driver.navigate().to("https://www.houseofem5.com/");
		ob.clickyearlysample();
		ob.clickonaddtocart();
	}
}
