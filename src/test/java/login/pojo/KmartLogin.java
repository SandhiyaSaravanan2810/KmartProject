package login.pojo;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KmartLogin extends BaseClass{
	public KmartLogin() {
		PageFactory.initElements(driver,this);
	}
	@CacheLookup
	@FindBy(xpath="(//span[@class=\"Iconstyled__StyledIcon-sc-1xx8c21-0 PHqzj icon\"])[4]")
	private WebElement signInbtn;
	
	@FindBy(id="username")
	private WebElement txtUsername;
	
	@FindBy(xpath="//button[text()=\"Continue to password\"]")
	private WebElement ContinueToPassbtn;
	
	@FindBy(id="password")
	private WebElement txtPassword;
	
	@FindBy(xpath="//button[text()=\"Sign in\"]")
	private WebElement finalsigninbtn;

	public WebElement getFinalsigninbtn() {
		return finalsigninbtn;
	}

	public void setFinalsigninbtn(WebElement finalsigninbtn) {
		this.finalsigninbtn = finalsigninbtn;
	}

	public WebElement getSignInbtn() {
		return signInbtn;
	}

	public WebElement getTxtUsername() {
		return txtUsername;
	}

	public WebElement getContinueToPassbtn() {
		return ContinueToPassbtn;
	}

	public WebElement getTxtPassword() {
		return txtPassword;
	}

	
	
}
