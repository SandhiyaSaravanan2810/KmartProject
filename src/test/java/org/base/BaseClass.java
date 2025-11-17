package org.base;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class BaseClass {
	public static WebDriver driver;
	public static Actions a;
	public static Robot r;
	public static TakesScreenshot tk;
	public static JavascriptExecutor js;
	public static Select s;

	public static void launchBrowser() {
		driver = new ChromeDriver();

	}

	public static void loadUrl(String url) {
		driver.get(url);

	}

	public static void maximize() {
		driver.manage().window().maximize();
	}

	public static void toTittle() {
		String title = driver.getTitle();
		System.out.println(title);

	}

	public static void toCurrentUrl() {
		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);

	}

	public static void toPass(WebElement element, String text) {
		element.sendKeys(text);

	}

	public static void toClick(WebElement element) {
		element.click();

	}

	public static void toQuit() {
		driver.quit();
	}

	public static void existingText(WebElement element) {
		String text = element.getText();
		System.out.println(text);
	}

	public static void toAttribute(WebElement element) {
		String attribute = element.getAttribute("value");
		System.out.println(attribute);

	}

	public static void toAlertAccept() {
		Alert al = driver.switchTo().alert();
		al.accept();

	}

	public static void toAlertDismiss() {
		Alert al = driver.switchTo().alert();
		al.dismiss();
	}

	public static void toMoveToElement(WebElement element) {
		a = new Actions(driver);
		a.moveToElement(element).perform();

	}

	public static void toDragAndDrop(WebElement source, WebElement dest) {
		a.dragAndDrop(source, dest).perform();

	}

	public static void toDoubleClick(WebElement element) {
		a.doubleClick(element).perform();

	}

	public static void toContextClick(WebElement element) {
		a.contextClick(element).perform();

	}

	public static void toDown(WebElement element) {
		a.keyDown(element, Keys.SHIFT).perform();

	}

	public static void toUp(WebElement element) {
		a.keyUp(element, Keys.SHIFT).perform();

	}

	public static void toPassKeys(WebElement element) {
		a.sendKeys(element, "value").perform();

	}

	public static void toEnter() throws AWTException {
		r = new Robot();
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);

	}

	public static void toTab() {
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
	}

	public static void toShiftKey() {
		r.keyPress(KeyEvent.VK_SHIFT);
		r.keyRelease(KeyEvent.VK_SHIFT);
	}

	public static void toCtrlKey() {
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_CONTROL);
	}

	public static void toTakeScreenShots() throws IOException {
		tk = (TakesScreenshot) driver;
		File temp = tk.getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\Sandhiya Saravanan\\OneDrive\\Documents\\eclipse\\My Project\\Shopify\\Screenshots");
		Files.copy(temp, dest);
	}
	public static void toScroll(WebElement element1, WebElement element2) {
		 js=(JavascriptExecutor)driver;
		 js.executeScript("aarguments[0].scrollIntoView(true)", element1);
		 js.executeScript("arguments[0].scrollIntoView(false)", element2);
	}
	public static void jsSendKeys(WebElement element) {
		js.executeScript("arguments[0].setAttribute('value','text')", element);

	}
	public static void jsGetAttribute(WebElement element) {
	Object o2 = js.executeScript("return arguments[0].getAttribute('value')", element);
	String s=(String)o2;
	System.out.println(s);

	}
	public static void jsClick(WebElement element) {
		js.executeScript("arguments[0].click()", element);

	}
	public static void toWindowHandle() {
		String parentId = driver.getWindowHandle();
		Set<String> allWindoows = driver.getWindowHandles();
		for (String s : allWindoows) {
			if (!s.equals(allWindoows) ){
				driver.switchTo().window(s);
				
			}
			
		}
		driver.switchTo().window(parentId);
		driver.switchTo().defaultContent();
		
	}
	public static void selectByIndex(int index) {
		s.selectByIndex(index);
	}
	public static void selectByValue(String value) {
		s.selectByValue(value);

	}
	public static void selectByVisibleText(String text) {
		s.selectByVisibleText(text);
	}
	public static void toGetAllOptions(WebElement element) {
		Select s=new Select(element);
		List<WebElement> options = s.getOptions();
		for (WebElement w1 : options) {
			System.out.println(w1.getText());
		}
		for (WebElement w2 : options) {
			System.out.println(w2.getAttribute("value"));
			
		}
	}
	public static void getAllSelectedOptions() {
		List<WebElement> allSelectedOptions = s.getAllSelectedOptions();
		for (WebElement webElement : allSelectedOptions) {
			System.out.println(webElement.getText());
			
		}

	}
}
