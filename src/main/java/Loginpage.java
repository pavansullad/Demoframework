import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {

	private WebDriver driver;
	private WebDriverUtils utils;
	
	private By usernameField=By.id("user-name");
	private By passwordfield=By.id("password");
	
	private By loginbutton= By.id("login-button");
	private By getErrormessage= By.xpath("//h3[@data-test='error']");
	
	public Loginpage(WebDriver driver) {
		this.driver=driver;
		this.utils=new WebDriverUtils(driver);
	}
	
	public void enterUsername(String username) {
	utils.waitforElementtoBeVisible(usernameField,10);
	utils.sendText(usernameField, username);
	}
	
	public void enterPassword(String password) {
		utils.waitforElementtoBeVisible(passwordfield,10);
		utils.sendText(passwordfield,password);
		}
	
	public void clickloginbutton() {
		utils.waitforElementTobeclickable(loginbutton, 10);
		utils.clickElement(loginbutton);
		
	}
	public void login (String username,String password) {
	enterUsername(username);
	  enterPassword(password);
       clickloginbutton();	
	}

public String getErrormessage() {
    utils.waitforElementtoBeVisible(getErrormessage, 10);
return driver.findElement(By.xpath("//h3[@data-test='error']")).getText();
}
}
