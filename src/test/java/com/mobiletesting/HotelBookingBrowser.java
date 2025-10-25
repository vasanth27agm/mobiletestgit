package com.mobiletesting;

import java.time.Duration;
import java.util.List;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.Select;

import io.appium.java_client.AppiumDriver;

public class HotelBookingBrowser {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		DesiredCapabilities capabilities = new DesiredCapabilities();

		capabilities.setCapability("appium:deviceName", "emulator-5554");
		capabilities.setCapability("platformName", "Android");
		capabilities.setCapability("appium:platformVersion", "16");
		capabilities.setCapability("appium:browserName", "chrome");
		capabilities.setCapability("appium:automationName", "uiAutomator2");

		driver = new AppiumDriver(capabilities);
		driver.get("https://omrbranch.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// 1.Login

		WebElement txtUserName = driver.findElement(By.id("email"));
		txtUserName.sendKeys("vasanth27agm@gmail.com");
		WebElement txtPassword = driver.findElement(By.id("pass"));
		txtPassword.sendKeys("Vasanth@27");
		WebElement btnLogin = driver.findElement(By.xpath("//button[@value='login']"));
		btnLogin.click();

		// 2.Print Welcome User

		WebElement printUser = driver.findElement(By.xpath("//a[@data-testid='username']"));
		System.out.println(printUser.getText());

		// 3.Select Hotel

		WebElement selectState = driver.findElement(By.id("state"));
		Select selectStateIn = new Select(selectState);
		selectStateIn.selectByVisibleText("Andhra Pradesh");

		WebElement selectCity = driver.findElement(By.id("city"));
		Select selectCityIn = new Select(selectCity);
		selectCityIn.selectByVisibleText("Visakhapatnam");

		WebElement selectRoomType = driver.findElement(By.id("room_type"));
		Select selectRoom = new Select(selectRoomType);
		selectRoom.selectByVisibleText("Luxury");

		new Select(selectRoomType);
		selectRoom.selectByVisibleText("Standard");

		new Select(selectRoomType);
		selectRoom.selectByVisibleText("Deluxe");

		Select selectRoomSuite = new Select(selectRoomType);
		selectRoomSuite.selectByVisibleText("Suite");

		Select selectRoomStud = new Select(selectRoomType);
		selectRoomStud.selectByVisibleText("Studio");

		WebElement checkInDate = driver.findElement(By.name("check_in"));
		checkInDate.click();

		WebElement selectDate = driver.findElement(By.xpath("//a[text()='27']"));
		selectDate.click();

		WebElement checkOutDate = driver.findElement(By.name("check_out"));
		checkOutDate.click();

		WebElement selectCheckOutDate = driver.findElement(By.xpath("//a[text()='29']"));
		selectCheckOutDate.click();

		WebElement roomNo = driver.findElement(By.id("no_rooms"));
		Select selectRoomsCount = new Select(roomNo);
		selectRoomsCount.selectByVisibleText("1-One");

		WebElement adults = driver.findElement(By.id("no_adults"));
		Select selAdults = new Select(adults);
		selAdults.selectByVisibleText("2-Two");

		WebElement child = driver.findElement(By.id("no_child"));
		child.sendKeys("1");

		WebElement frame = driver.findElement(By.id("hotelsearch_iframe"));
		driver.switchTo().frame(frame);

		WebElement searchBtn = driver.findElement(By.xpath("//button[text()='Search']"));
		searchBtn.click();

		driver.switchTo().defaultContent();

		WebElement hotelText = driver.findElement(By.xpath("//h5[text()='Select Hotel']"));
		System.out.println(hotelText.getText());

		List<WebElement> hotels = driver.findElements(By.xpath("//div[@class='fliter_box_inner mb-4']//h5"));

		for (WebElement hotel : hotels) {
			System.out.println("Hotel: " + hotel.getText());
		}
		List<WebElement> hotelPrice = driver.findElements(By.xpath("//div[@class='fliter_box_inner mb-4']//h2"));
		System.out.println("Hotel Price Without GST ");
		System.out.println("------------");
		for (WebElement hotelPriceWithOutGst : hotelPrice) {
			String text = hotelPriceWithOutGst.getText();
			text = text.replace("$", "").replace(",", "");
			System.out.println(text);
		}
		List<WebElement> totalCost = driver.findElements(By.xpath("//strong[@class='total-prize']"));
		System.out.println("Hotel Price With GST ");
		System.out.println("------------");
		for (WebElement hotelPriceWithGst : totalCost) {
			String text = hotelPriceWithGst.getText();
			text = text.replace("$", "").replace(",", "");
			System.out.println(text);

		}

		List<WebElement> selectHotel = driver.findElements(By.xpath("//a[text()='Continue']"));
		WebElement lastHotel = selectHotel.get(selectHotel.size() - 1);
		lastHotel.click();

		Alert alert = driver.switchTo().alert();
		alert.accept();

		WebElement bookHotelText = driver.findElement(By.xpath("//h2[contains(text(),'Book Hotel')]"));
		System.out.println(bookHotelText.getText());

		WebElement btnRadio = driver.findElement(By.id("own"));
		btnRadio.click();

		WebElement salutation = driver.findElement(By.id("user_title"));
		Select selectSalutation = new Select(salutation);
		selectSalutation.selectByVisibleText("Mr.");

		WebElement txtFirstName = driver.findElement(By.id("first_name"));
		txtFirstName.sendKeys("Vasanth");

		WebElement txtLastName = driver.findElement(By.id("last_name"));
		txtLastName.sendKeys("Arumugam");

		WebElement txtMobile = driver.findElement(By.id("user_phone"));
		txtMobile.sendKeys("9789676087");

		WebElement txtEmail = driver.findElement(By.id("user_email"));
		txtEmail.sendKeys("vasanth27agm@gmail.com");

		WebElement gstRadio = driver.findElement(By.id("gst"));
		gstRadio.click();

		WebElement txtRegNo = driver.findElement(By.id("gst_registration"));
		txtRegNo.sendKeys("9043592058");

		WebElement txtCompanyName = driver.findElement(By.id("company_name"));
		txtCompanyName.sendKeys("Greens Tech OMR Branch");

		WebElement txtAddress = driver.findElement(By.id("company_address"));
		txtAddress.sendKeys("Thoraipakkam");

		WebElement btnNext = driver.findElement(By.xpath("//button[text()='Next']"));
		btnNext.click();

		WebElement spclReq = driver.findElement(By.id("late"));
		spclReq.click();

		WebElement clickBtnNext = driver.findElement(By.id("step2next"));
		clickBtnNext.click();

		WebElement paymentMethod = driver.findElement(By.xpath("//div[@class='credit-card pm']"));
		paymentMethod.click();

		WebElement cardType = driver.findElement(By.id("payment_type"));
		Select selectCard = new Select(cardType);
		selectCard.selectByVisibleText("Debit Card");

		WebElement card = driver.findElement(By.id("card_type"));
		Select cardName = new Select(card);
		cardName.selectByVisibleText("Visa");

		WebElement txtCardNo = driver.findElement(By.id("card_no"));
		txtCardNo.sendKeys("5555555555552222");

		WebElement txtCardName = driver.findElement(By.id("card_name"));
		txtCardName.sendKeys("Vasanth A");

		WebElement cardMonth = driver.findElement(By.id("card_month"));
		Select selectCardMonth = new Select(cardMonth);
		selectCardMonth.selectByVisibleText("January");

		WebElement cardYear = driver.findElement(By.id("card_year"));
		Select selectCardYear = new Select(cardYear);
		selectCardYear.selectByVisibleText("2028");

		WebElement txtCvv = driver.findElement(By.id("cvv"));
		txtCvv.sendKeys("866");

		WebElement btnSubmit = driver.findElement(By.xpath("//button[@class='btn filter_btn']"));
		btnSubmit.click();

		WebElement orderId = driver.findElement(By.xpath("//Strong[contains(text(),'#')]"));
		String order = orderId.getText();
		order = order.replaceAll("#", "");
		System.out.println("Order Id is : " + order);

		WebElement bookingConfirm = driver.findElement(By.name("booking-code"));
		String text = bookingConfirm.getText();
		text = text.substring(12, 32);
		System.out.println(text);

		WebElement bookingConfirmHotel = driver
				.findElement(By.xpath("//Strong[contains(text(),'Sai Vishram Business Hotel')]"));
		System.out.println(bookingConfirmHotel.getText());

		WebElement myBookings = driver.findElement(By.xpath("//button[text()='My Booking']"));
		myBookings.click();

		WebElement searchHotelByOrderId = driver.findElement(By.name("search"));
		searchHotelByOrderId.sendKeys(order);

		WebElement editBooking = driver.findElement(By.xpath("//button[text()='Edit']"));
		editBooking.click();

		WebElement updateCheckIn = driver.findElement(By.name("check_in"));
		updateCheckIn.click();
		WebElement updateDate = driver.findElement(By.xpath("//a[text()='28']"));
		updateDate.click();

		WebElement updateCheckOut = driver.findElement(By.name("check_out"));
		updateCheckOut.click();
		WebElement updateDateOut = driver.findElement(By.xpath("//a[text()='30']"));
		updateDateOut.click();
		WebElement btnConfirm = driver.findElement(By.xpath("//button[@type='submit']"));
		btnConfirm.click();

		WebElement updateMesageText = driver.findElement(By.xpath("//li[text()='Booking updated successfully']"));
		System.out.println(updateMesageText.getText());

		WebElement searchHotelByOrderIdCancel = driver.findElement(By.name("search"));
		searchHotelByOrderIdCancel.sendKeys(order);

		WebElement btnCancel = driver.findElement(By.xpath("//a[text()='Cancel']"));
		btnCancel.click();

		Alert alertCancel = driver.switchTo().alert();
		alertCancel.accept();

		WebElement hotelCancelled = driver.findElement(By.xpath("//button[text()='Cancelled']"));
		WebElement cancelMsg = driver.findElement(By.xpath("//li[text()='Your booking cancelled successfully']"));
		System.out.println(cancelMsg.getText());



}
}