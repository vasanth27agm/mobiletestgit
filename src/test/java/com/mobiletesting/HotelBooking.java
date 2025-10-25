package com.mobiletesting;


import java.awt.Dimension;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;



import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.PointerInput.Kind;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class HotelBooking {
	
	
	static AndroidDriver driver;

	public static void swipe() {
		org.openqa.selenium.Dimension size = driver.manage().window().getSize();
		int height = (int) size.getHeight();
		int width = (int) size.getWidth();

		int starty = (int) (height * 0.8);
		int endy = (int) (height * 0.2);
		int centerx = (int) (width * 0.5);

		PointerInput input = new PointerInput(Kind.TOUCH, "finger 1");
		Sequence sequenc = new Sequence(input, 1);

		sequenc.addAction(
				input.createPointerMove(Duration.ofSeconds(0), PointerInput.Origin.viewport(), centerx, starty));
		sequenc.addAction(input.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		sequenc.addAction(
				input.createPointerMove(Duration.ofSeconds(1), PointerInput.Origin.viewport(), centerx, endy));
		sequenc.addAction(input.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		List<Sequence> asList = Arrays.asList(sequenc);
		RemoteWebDriver rDriver = (RemoteWebDriver) driver;
		rDriver.perform(asList);

	}

	public static void swipeManyTimes() {

		List<WebElement> elements = driver.findElements(By.xpath("//*[@text='Continue']"));

		while (elements.isEmpty()) {

			swipe();
			elements = driver.findElements(By.xpath("//*[@text='Continue']"));

		}

		WebElement element = driver.findElement(By.xpath("//*[@text='Continue']"));
		element.click();

	}

	public static void main(String[] args) throws InterruptedException {

		// set desired capabilities

		DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setCapability("appium:deviceName", "WW7HPZP7PJPZMVBA");
		capabilities.setCapability("platformName", "Android");
		capabilities.setCapability("appium:automationName", "UiAutomator2");
		capabilities.setCapability("appium:appActivity", "com.omr_branch.MainActivity");
		capabilities.setCapability("appium:platformVersion", "13.0");
		capabilities.setCapability("appium:appPackage", "com.omr_branch");

		driver = new AndroidDriver(capabilities);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		WebElement txtAutomationCourse = driver
				.findElement(By.xpath("//android.widget.TextView[@resource-id=\"login_joining_automation_text\"]"));
		String textAutomationCourse = txtAutomationCourse.getText();

		System.out.println("Automation text" + textAutomationCourse);

		WebElement txtBoxEmailId = driver.findElement(By.xpath("//*[@text='Email Address']"));
		txtBoxEmailId.sendKeys("vasanth27agm@gmail.com");

		WebElement txtBoxPassword = driver.findElement(By.xpath("//*[@text='Password']"));
		txtBoxPassword.sendKeys("Vasanth@27");

		WebElement btnlogin = driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id=\"login_button\"]"));
		btnlogin.click();

		WebElement txtExploreHotel = driver
				.findElement(By.xpath("//android.widget.TextView[@resource-id=\"search_explore_hotel\"]"));
		String exploreHotelText = txtExploreHotel.getText();

		System.out.println("Explore Hotel Text" + exploreHotelText);

		WebElement ddSelectState = driver.findElement(By.xpath("//android.widget.TextView[@text=\"Select State\"]"));
		ddSelectState.click();

		WebElement textKerala = driver.findElement(By.xpath("//android.view.ViewGroup[@content-desc=\"Kerala\"]"));
		textKerala.click();

		WebElement ddSelectCity = driver.findElement(By.xpath("//android.widget.TextView[@text=\"Select City\"]"));

		ddSelectCity.click();

		WebElement txtThiruvanthapuram = driver
				.findElement(By.xpath("//android.widget.TextView[@text=\"Thiruvananthapuram\"]"));

		txtThiruvanthapuram.click();

		WebElement ddSelectroomType = driver
				.findElement(By.xpath("//android.widget.TextView[@text=\"Select Room Type\"]"));
		ddSelectroomType.click();

		WebElement txtSuite = driver.findElement(By.xpath("//android.widget.TextView[@text=\"Suite\"]"));
		txtSuite.click();

		WebElement checkInDate = driver
				.findElement(By.xpath("//android.widget.EditText[@content-desc=\"search_select_checkin\"]"));
		checkInDate.click();

		WebElement txtOkDate = driver
				.findElement(By.xpath("//android.widget.Button[@resource-id=\"android:id/button1\"]"));

		txtOkDate.click();

		WebElement checkOutDate = driver
				.findElement(By.xpath("//android.widget.EditText[@content-desc=\"search_select_checkout\"]"));

		checkOutDate.click();

		WebElement txtOkCheckOutDate = driver
				.findElement(By.xpath("//android.widget.Button[@resource-id=\"android:id/button1\"]"));

		txtOkCheckOutDate.click();

		WebElement ddNoOfRoom = driver.findElement(By.xpath("//android.widget.TextView[@text=\"No. Of Room\"]"));
		ddNoOfRoom.click();

		WebElement txtNoOfRoom = driver.findElement(By.xpath("//android.view.ViewGroup[@content-desc=\"1-One\"]"));
		txtNoOfRoom.click();

		WebElement ddNoOfAdults = driver.findElement(By.xpath("//android.widget.TextView[@text=\"No. Of Adults\"]"));

		ddNoOfAdults.click();

		WebElement txtNoOfAdult = driver.findElement(By.xpath("//android.widget.TextView[@text=\"2-Two\"]"));
		txtNoOfAdult.click();

		WebElement txtBoxNoOfChildren = driver
				.findElement(By.xpath("//android.widget.EditText[@content-desc=\"search_no_of_children\"]"));
		txtBoxNoOfChildren.sendKeys("1");

		swipe();

		Thread.sleep(3000);

		WebElement btnSearch = driver.findElement(By.xpath("//android.widget.TextView[@text=\"Search\"]"));
		btnSearch.click();

		WebElement txtSelectHotel = driver
				.findElement(By.xpath("//android.widget.TextView[@resource-id=\"select_hotel_text\"]"));
		String hotelText = txtSelectHotel.getText();

		System.out.println("Hotel Text" + hotelText);

		Thread.sleep(3000);

		List<WebElement> elements = driver.findElements(By.xpath("//*[@text='Continue']"));

		while (elements.isEmpty()) {
			swipe();
			elements = driver.findElements(By.xpath("//*[@text='Continue']"));
		}
		driver.findElement(By.xpath("//*[@text='Continue']")).click();

		WebElement popupOkOption = driver
				.findElement(By.xpath("//android.widget.Button[@resource-id=\"android:id/button2\"]"));
		popupOkOption.click();

		Thread.sleep(3000);

		// swipe 5
		swipe();
		WebElement rdoBtnMySelf = driver.findElement(By.xpath(
				"(//android.view.ViewGroup[@resource-id=\"book_hotel_booking_for\"])[1]/android.widget.ImageView"));
		rdoBtnMySelf.click();
		WebElement ddSelectSaluation = driver
				.findElement(By.xpath("//android.widget.TextView[@text=\"Select Salutation\"]"));
		ddSelectSaluation.click();

		WebElement textmr = driver.findElement(By.xpath("//android.widget.TextView[@text=\"Mr.\"]"));
		textmr.click();

		// swipe 6
		Thread.sleep(3000);
		swipe();
		WebElement txtBoxFirstName = driver
				.findElement(By.xpath("//android.widget.EditText[@content-desc=\"book_hotel_first_name\"]"));
		txtBoxFirstName.sendKeys("Vasanth");

		WebElement txtBoxLastName = driver
				.findElement(By.xpath("//android.widget.EditText[@content-desc=\"book_hotel_last_name\"]"));
		txtBoxLastName.sendKeys("Arumugam");

		WebElement txtBoxMobileNo = driver
				.findElement(By.xpath("//android.widget.EditText[@content-desc=\"book_hotel_mobile_no\"]"));
		txtBoxMobileNo.sendKeys("9789676087");

		WebElement txtBoxEmailId1 = driver
				.findElement(By.xpath("//android.widget.EditText[@content-desc=\"book_hotel_email\"]"));
		txtBoxEmailId1.sendKeys("vasanth27agm@gmail.com");

		WebElement chkBoxGstDetails = driver.findElement(
				By.xpath("//android.view.ViewGroup[@resource-id=\"book_hotel_enter_gst\"]/android.widget.ImageView"));
		chkBoxGstDetails.click();

		// swipe 7
		Thread.sleep(3000);
		swipe();
		WebElement txtBoxRegistrationNo = driver
				.findElement(By.xpath("//android.widget.EditText[@content-desc=\"book_hotel_registration\"]"));
		txtBoxRegistrationNo.sendKeys("9043592058");

		WebElement txtBoxEnterCpnyName = driver
				.findElement(By.xpath("//android.widget.EditText[@content-desc=\"book_hotel_company_name\"]"));
		txtBoxEnterCpnyName.sendKeys("Greens Tech OMR Branch");

		WebElement txtBoxEnterCpnyAddress = driver
				.findElement(By.xpath("//android.widget.EditText[@content-desc=\"book_hotel_company_address\"]"));
		txtBoxEnterCpnyAddress.sendKeys("Thoraipakkam");

		WebElement btnNext = driver.findElement(By.xpath("//android.widget.TextView[@text=\"Next\"]"));
		btnNext.click();

		WebElement smokingRoom = driver
				.findElement(By.xpath("//android.widget.TextView[@resource-id=\"filter_option_smoking\"]"));
		smokingRoom.click();

		WebElement btnNext1 = driver.findElement(By.xpath("//android.widget.TextView[@text=\"Next\"]"));
		btnNext1.click();
		Thread.sleep(15000);

		WebElement upiOption = driver.findElement(By.xpath("//android.widget.TextView[@text=\"UPI\"]"));
		upiOption.click();

		// swipe 7
		swipe();
		WebElement txtBoxUpiId = driver.findElement(By.xpath("//android.widget.EditText[@resource-id=\"upi_id\"]"));
		txtBoxUpiId.sendKeys("seleniumtraining@vbc");

		WebElement btnNext2 = driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"submitBtn\"]"));
		btnNext2.click();
		Thread.sleep(3000);

		WebElement textOrderId = driver
				.findElement(By.xpath("//android.widget.TextView[contains(@text, 'Booking is Confirmed')]"));
		String text = textOrderId.getText();

		String orderId = text.split(" ")[0];
		System.out.println("Order ID:" + orderId);

//		String context = driver.getContext();
//		System.out.println("Current context is" + context);
//		
//		Set<String> contextHandles = driver.getContextHandles();
//		System.out.println("Context handles" + contextHandles);
//
//		driver.context("WEBVIEW_com.omr_branch");
		
		

//		
//		String context = driver.getContext();
//		System.out.println("current context" + context);
//
//		Set<String> contextHandles = driver.getContextHandles();
//		System.out.println("Context handles" + contextHandles);
//		
//		
//		driver.context("WEBVIEW_com.omr_branch");
//		
//		
//		WebElement paymenttype = driver.findElement(By.xpath("//select[@id='payment_type']"));
//		Select sc=new Select(paymenttype);
//		sc.selectByValue("debit_card");
//		driver.context("NATIVE_APP");

		// submir click


	
	
		}


}
	
	
	