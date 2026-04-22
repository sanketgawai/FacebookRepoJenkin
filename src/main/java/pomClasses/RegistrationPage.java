package pomClasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.Utils;

public class RegistrationPage extends Utils {

	  WebDriver driver;

	    public RegistrationPage(WebDriver driver) {
	    	super(driver);
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(xpath = "//label[text()='First name']/preceding-sibling::input")
	    WebElement firstName;

	    @FindBy(xpath = "//label[text()='Surname']/preceding-sibling::input")
	    WebElement surName;

	    @FindBy(xpath = "//span[text()='Day']/parent::div")
	    WebElement dayField;

	    @FindBy(xpath = "//span[text()='Month']/parent::div")
	    WebElement monthField;

	    @FindBy(xpath = "//span[text()='Year']/parent::div")
	    WebElement yearField;

	    @FindBy(xpath = "//span[text()='Select your gender']/parent::div")
	    WebElement genderField;

	    @FindBy(xpath = "//label[text()='Mobile number or email address']/preceding-sibling::input")
	    WebElement emailField;

	    @FindBy(xpath = "//label[text()='Password']/preceding-sibling::input")
	    WebElement passwordField;

	    @FindBy(xpath = "//span[text()='Submit']/parent::span/parent::div/parent::div/parent::div")
	    WebElement submitButton;

	    // Dynamic element getters
	    public WebElement day(String no) {
	        return driver.findElement(By.xpath("//div[text()='" + no + "']"));
	    }

	    public WebElement selectMonth(String month) {
	        return driver.findElement(By.xpath("//div[text()='" + month + "']"));
	    }

	    public WebElement selectYear(String year) {
	        return driver.findElement(By.xpath("//div[text()='" + year + "']"));
	    }

	    public WebElement selectGender(String gender) {
	        return driver.findElement(By.xpath("//div[text()='" + gender + "']"));
	    }

	    // Registration method
	    public void registration(String firstNam, String lastNam, String day, String month, String year, String gender, String email, String password) {
	        firstName.sendKeys(firstNam);
	        surName.sendKeys(lastNam);

	        // Day
	        dayField.click();
	        WebElement dayElement = day(day);
	        waitForWebElement(driver, dayElement);
	        dayElement.click();

	        // Month
	        monthField.click();
	        WebElement monthElement = selectMonth(month);
	        waitForWebElement(driver, monthElement);
	        monthElement.click();

	        // Year
	        yearField.click();
	        WebElement yearElement = selectYear(year);
	        waitForWebElement(driver, yearElement);
	        yearElement.click();

	        // Gender
	        genderField.click();
	        WebElement genderElement = selectGender(gender);
	        waitForWebElement(driver, genderElement);
	        genderElement.click();

	        // Email & Password
	        emailField.sendKeys(email);
	        passwordField.sendKeys(password);

	        // Submit button click if enabled
	        if (verifySubmitButtonisEnable()) {
	            submitButton.click();
	        } else {
	            System.out.println("Submit button is disabled!");
	        }
	    }

	    public boolean verifySubmitButtonisEnable() {
	        return submitButton.isEnabled();
	    }
	

	
}
