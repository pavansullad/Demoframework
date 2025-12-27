import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * this class will contain generic method that are reusable
 */
public class WebDriverUtils {

    private WebDriver driver;

    // constructor
    public WebDriverUtils(WebDriver driver) {
        this.driver = driver;
    }

    public void waitforElementtoBeVisible(By locator, int timeoutInseconds) {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(timeoutInseconds));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void waitforElementTobeclickable(By locator, int timeoutInseconds) {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(timeoutInseconds));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // click element
    public void clickElement(By locator) {
        WebElement ele = driver.findElement(locator);
        ele.click();
    }

    public void sendText(By locator, String txt) {
        WebElement ele = driver.findElement(locator);
        ele.sendKeys(txt);
    }


		  
	public void acceptAlert() {
		Alert alert= driver.switchTo().alert();
		alert.accept();
		}
	public void dismissalert() {
		Alert alert= driver.switchTo().alert();
				alert.dismiss();
	}
		public void takescreenshot(String filepath) {
			
		}
	}
		  
	  

