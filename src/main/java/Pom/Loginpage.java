package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {

	
	WebDriver driver; 
	 public Loginpage(WebDriver driver) {
		 this.driver = driver; 
	        PageFactory.initElements(driver, this);
	    }
	
	
	@FindBy(xpath="//a[@id='login_Layer']") private WebElement loginclick;
	@FindBy(xpath="(//div[@class='form-row']/input)[1]") private WebElement username;
	@FindBy(xpath="(//div[@class='form-row']/input)[2]") private WebElement password;
	@FindBy(xpath="//button[text()='Login']") private WebElement submit;
	@FindBy(xpath="//img[@class='nI-gNb-icon-img']") private WebElement profile;
	@FindBy(xpath="//a[text()='View & Update Profile']") private WebElement ViewUpdateProfile;
	@FindBy(xpath="(//div[@id='result']/following-sibling::input)[1]") private WebElement updateResume;
	
	
	
	public void loginClick() {
		loginclick.click();
	}
	
	public void sendUserName(String name) {
		username.sendKeys(name);
	}
	
	public void sendPassWord(String pass) {
		password.sendKeys(pass);
	}
	public void loginSubmit() {
		submit.click();
	}
	public void loginProfile() {
		profile.click();
	}
	public void loginViewUpdateProfile() {
		ViewUpdateProfile.click();
	}
	
	public void clickupdateResume() {
		updateResume.click();
	}
	
}
