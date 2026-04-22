package utils;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
public class Utils {

	WebDriver driver;
	JavascriptExecutor js;
	Actions act;

	
	public Utils(WebDriver driver) {
		this.driver = driver;
		JavascriptExecutor js = (JavascriptExecutor)driver;
		act = new Actions(driver);
	}

	public void waitForWebElement(WebDriver driver, WebElement ele)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        try {
            wait.until(ExpectedConditions.visibilityOf(ele));
        } catch(Exception e) {
            System.out.println("Element not found or not visible: " + ele);
            throw e;
        }
    }
		
	public void scrollDown()
	{
		js.executeScript("window.scrollBy(0,500");
	}
	
	public void scrollIntoView(WebElement ele) 
    {
		js.executeScript("arguments[0].scrollIntoView(true);", ele);
    }
	
	public void clickOnAndOpenInAnotherTabUsingKey(WebElement ele)
	{
		//ele.sendKeys(Keys.chord(Keys.CONTROL,Keys.ENTER));
		ele.sendKeys(Keys.chord(Keys.CONTROL,Keys.ENTER));
	}
	
	public void clickOnAndOpenInAnotherTabUsingActionClass(WebElement ele)
	{
		//act.keyDown(Keys.CONTROL).click(ele).keyUp(Keys.CONTROL).build().perform();
		act.keyDown(Keys.CONTROL).click(ele).keyUp(Keys.CONTROL).build().perform();
	}
	
	public void switchToNewWindow(Set<String> oldWindows) 
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(d -> d.getWindowHandles().size() > oldWindows.size());

	    Set<String> newWindows = driver.getWindowHandles();
	    newWindows.removeAll(oldWindows);

	    if (newWindows.size() == 1) {
	        driver.switchTo().window(newWindows.iterator().next());
	    } else {
	        throw new RuntimeException("Unexpected number of new windows: " + newWindows.size());
	    }
	}
	
	
	// =========================================================
    // ================= CUSTOM HEALING LAYER ==================
    // =========================================================

    // ⭐ SAFE CLICK (retry + stale handling)
    public void safeClick(WebElement ele) {
        int attempts = 0;

        while (attempts < 2) {
            try {
                ele.click();
                return;
            } catch (StaleElementReferenceException | ElementClickInterceptedException e) {
                attempts++;
            }
        }

        throw new RuntimeException("safeClick failed after retries");
    }

    // ⭐ SAFE SEND KEYS
    public void safeSendKeys(WebElement ele, String value) {
        int attempts = 0;

        while (attempts < 2) {
            try {
                ele.clear();
                ele.sendKeys(value);
                return;
            } catch (StaleElementReferenceException | ElementNotInteractableException e) {
                attempts++;
            }
        }

        throw new RuntimeException("safeSendKeys failed after retries");
    }

    // ⭐ SAFE GET TEXT
    public String safeGetText(WebElement ele) {
        int attempts = 0;

        while (attempts < 2) {
            try {
                return ele.getText();
            } catch (StaleElementReferenceException e) {
                attempts++;
            }
        }

        throw new RuntimeException("safeGetText failed");
    }
	
}
