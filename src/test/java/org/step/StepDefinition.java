package org.step;

import org.base.BaseClass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import login.pojo.KmartLogin;

public class StepDefinition extends BaseClass {
	public KmartLogin k;

	@Given("user is in signin page")
	public void user_is_in_signin_page() {

		launchBrowser();
		loadUrl("https://www.kmart.com.au/");
		maximize();
	}

	@Given("user enter the signin button")
	public void user_enter_the_signin_button() {
		k=new KmartLogin();
		toClick(k.getSignInbtn());
	}

	@When("user enter the emailid")
	public void user_enter_the_emailid() {
		toPass(k.getTxtUsername(), "sandhiyasara03@gmail.com");
		toClick(k.getContinueToPassbtn());

	}

	@When("user enter the password")
	public void user_enter_the_password() {
		toPass(k.getTxtPassword(), "sandhiya@123");
	}

	@Then("user click the signin button")
	public void user_click_the_signin_button() {
		toClick(k.getFinalsigninbtn());
	}

}
