package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.Utils;

public class HomePage extends Utils{




	WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		super(driver);
		this.driver = driver; 
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//label[contains(text(),'Email address or mobile number')]/preceding-sibling::input")
	private WebElement email;
	
	@FindBy(xpath="//label[text()='Password']/parent::div/input")
	private WebElement password;
	
	@FindBy(xpath="//span[text()='Log in']/ancestor::div[4]")
	private WebElement loginButton;
	
	@FindBy(xpath="//span[text()='Create new account']/ancestor::div[3]")
	private WebElement createNewAccount;
	
	//span[contains(text(),"incorrect")]
	@FindBy(xpath="//span[contains(text(),'incorrect')]")
	private WebElement errorMsg;
	
//	public void login(String userEmail,String userPassword)
//	{
//		email.sendKeys(userEmail);
//		password.sendKeys(userPassword);
//		loginButton.click();
//	}
//	
//	public String getErrorMsg()
//	{
//		waitForWebElement(driver,errorMsg);
//		return errorMsg.getText();
//	}
//	
//	public void goToRegistrationPage()
//	{
//		createNewAccount.click();
//	}
	
	

    // ⭐ LOGIN (with custom healing applied internally)
    public void login(String userEmail, String userPassword) {
        safeSendKeys(email, userEmail);
        safeSendKeys(password, userPassword);
        safeClick(loginButton);
    }

    // ⭐ ERROR MESSAGE
    public String getErrorMsg() {
        waitForWebElement(driver, errorMsg);
        return safeGetText(errorMsg);
    }

    // ⭐ NAVIGATION
    public void goToRegistrationPage() {
        safeClick(createNewAccount);
    }
	
}
