package testClasses;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pomClasses.HomePage;
import testComponant.BaseTest;
import testData.LoginDataReadFromExcel;

public class LoginTest extends BaseTest {


    HomePage homePage;

    @BeforeMethod
    public void setup() throws IOException {
        driver = getDriver();        // initialize driver
        openApplication();           // open URL from BaseTest
    }
    
    @Test(enabled=false)
    public void verifyUserOnLoginPage()
    {
    	String actualUrl = driver.getCurrentUrl();
    	System.out.println(actualUrl);
    	Assert.assertEquals(actualUrl, "https://www.facebook.com/");
    }
    
    @Test()//retryAnalyzer = testComponant.Retry.class
    public void verifyUserOnLoginPageWithWrongUrl()//retryAnalyzer = testComponant.Retry.class
    {
    	String actualUrl = driver.getCurrentUrl();
    	System.out.println(actualUrl);
    	Assert.assertEquals(actualUrl, "https://www.fcebook.com/");
    }
													//packageName   //class name
	@Test(enabled=false,dataProvider="getLoginData",retryAnalyzer = testComponant.Retry.class)
	public void verifyLogin(HashMap<String,String> input) throws IOException
	{
		//openApplication();
		//driver =  getDriver();
		homePage = new HomePage(driver);
		homePage.login(input.get("email"), input.get("password"));
		homePage.getErrorMsg();
		//assert.assertEquals(homePage.getErrorMsg(), "The password you've entered is incorrect.");
		 String actualError = homePage.getErrorMsg();
		 System.out.println(homePage.getErrorMsg());
	    assertEquals(actualError.trim(), "The password you've entered is incorrect.");
	}
	
//	@DataProvider
//	public Object[][] getLoginData() throws IOException
//	{
//		//Object[][] data = {{},{},{}};
////		Object[][] data = {{"kaido@gmail.com","kaido123"},{"luffy@gmail.com","gear5"},{"zoro@gmail.com","santoryu"}};
////		return data;
//		
////		HashMap<String,String> hm1 = new HashMap<>();
////		HashMap<String,String> hm2 = new HashMap<>();
////	 	hm1.put("email", "kaido@gmail.com");
////	    hm1.put("password", "kaido123");
////	    hm2.put("email", "luffy@gmail.com");
////	    hm2.put("password", "gear5");
////		return new Object[][] {{hm1},{hm2}};
//		
////		LoginDataReadFromExcel LoginData = new LoginDataReadFromExcel();
////		String path = System.getProperty("user.dir")+"\\src\\test\\java\\testData\\FaceBookLogin.xlsx";
////		List<HashMap<String, String>> data = LoginData.getDataLoginData(path, "Login");
////		return data;
//		
//		 return LoginDataReadFromExcel.getLoginData();
//	}
	
	@DataProvider
    public Object[][] getLoginData() throws IOException {
        return LoginDataReadFromExcel.getLoginData();
    }
	
	
}
