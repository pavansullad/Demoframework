
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Logintest {
	
	WebDriver driver;
	Loginpage loginpage;
	@BeforeMethod
	public void setup() {
	driver=new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	loginpage= new Loginpage(driver);
	}
	@Test
	public void Succesfulllogintest() {
		loginpage.login("standard_user","secret_sauce");
       String ExpectedUrl=("https://www.saucedemo.com/inventory.html");
       Assert.assertEquals(driver.getCurrentUrl(),ExpectedUrl);
       System.out.println("Loggedin Succcesfully");
	}
	@Test
	public void testloginfailure() {
		loginpage.login("tets", "ewey34ye");
		String errormessage=loginpage.getErrormessage();
		Assert.assertTrue(errormessage.contains(" Username and password do not match"));
	}
@AfterMethod
	  public void terdown() {
		  driver.quit();
	  }
}
