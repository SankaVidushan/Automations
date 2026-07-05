package appiumtests;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

public class CalculatorTest {
	
	static AppiumDriver<MobileElement> driver;

	public static void main(String[] args) {
		
		try {
			openCalculator();
			
		}catch(Exception exp) {
			System.out.println(exp.getCause());
			System.out.println(exp.getMessage());
			exp.printStackTrace();
		}
		

	}
	
	public static void openCalculator() throws Exception {
		
		DesiredCapabilities cap = new DesiredCapabilities();
		
		cap.setCapability("deviceName", "HUAWEI Y6 Pro 2019");
		cap.setCapability("udid", "RBU6R19408006925");
		cap.setCapability("platformName", "Android");
		cap.setCapability("platformVersion", "9");
		cap.setCapability("automationName", "UiAutomator1");
		
		cap.setCapability("appPackage", "com.android.calculator2");
		cap.setCapability("appActivity", "com.android.calculator2.Calculator");
		
		URL url = new URL("http://127.0.0.1:4723/wd/hub");
		
		driver = new AppiumDriver<MobileElement>(url, cap);
		
		System.out.println("Application Started");
		
//		MobileElement button1 = driver.findElement(By.id("com.example.android.notepad:id/fab_add"));
//		MobileElement button2 = driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.RelativeLayout[1]/android.widget.LinearLayout/android.widget.RelativeLayout/android.widget.RelativeLayout/android.widget.ScrollView/android.widget.RelativeLayout/android.widget.LinearLayout[1]/android.widget.RelativeLayout/android.widget.Spinner/android.widget.LinearLayout/android.widget.LinearLayout/android.view.View"));
//		MobileElement button3 = driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.ListView/android.widget.RelativeLayout[4]/android.widget.RelativeLayout"));
//		MobileElement button2 = driver.findElement(By.id("com.example.android.notepad:id/notetext_textview"));
//		MobileElement type1 = driver.findElement(By.id("com.example.android.notepad:id/notetext_textview"));
//		
//		Thread.sleep(3000);
//		button1.click();
//		Thread.sleep(3000);
//		button2.click();
//		Thread.sleep(3000);
//		button3.click();
//		Thread.sleep(3000);
//		type1.sendKeys("Hello");
//		Thread.sleep(3000);
		
		
		
		
		MobileElement two = driver.findElement(By.id("com.android.calculator2:id/digit_2"));
		
		MobileElement plus = driver.findElement(By.id("com.android.calculator2:id/op_add"));
		
		MobileElement three = driver.findElement(By.id("com.android.calculator2:id/digit_3"));
		
		MobileElement equals = driver.findElement(By.id("com.android.calculator2:id/eq"));
		
		MobileElement result = driver.findElement(By.className("android.widget.EditText"));
		
		two.click();
		plus.click();
		three.click();
		equals.click();
		
		String res = result.getText();
		
		System.out.println("\nResult is : " + res);
		
		System.out.println("Automation is Completed");
		
	}

}
