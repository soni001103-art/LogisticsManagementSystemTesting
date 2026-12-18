package com.main;

import java.nio.file.Paths;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LogisticsTest {

    WebDriver driver;
    WebDriverWait wait;

    String url = Paths.get(
            "src/main/resources/Logistics.html")
            .toAbsolutePath()
            .toUri()
            .toString();


    // PAUSE METHOD

    public void pause() {

        try {

            Thread.sleep(2500);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        }

    }


    // BEFORE EACH TEST

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();

        wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        // MANAGE WINDOW

        driver.manage().window().maximize();

        driver.get(url);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("username")));

        pause();

    }


    // LOGIN HELPER

    public void validLogin() {

        driver.findElement(By.id("username"))
                .sendKeys("admin");

        pause();

        driver.findElement(By.id("password"))
                .sendKeys("admin123");

        pause();

        // ENTER KEY

        driver.findElement(By.id("password"))
                .sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("dashboard")));

        pause();

    }


    // SHIPMENT HELPER

    public void addShipmentDetails() {

        driver.findElement(By.id("shipmentId"))
                .sendKeys("S101");

        driver.findElement(By.id("customerName"))
                .sendKeys("Rahul Sharma");

        driver.findElement(By.id("contactNumber"))
                .sendKeys("9876543210");

        driver.findElement(By.id("pickupLocation"))
                .sendKeys("Mumbai");

        driver.findElement(By.id("destination"))
                .sendKeys("Pune");

        driver.findElement(By.id("shipmentDate"))
                .sendKeys("2026-12-18");

        Select packageType = new Select(
                driver.findElement(By.id("packageType")));

        packageType.selectByVisibleText("Electronics");

        driver.findElement(By.id("fragile")).click();

        driver.findElement(By.id("addShipment")).click();

        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.id("shipmentMessage"),
                "Shipment added successfully"));

    }


    // DRIVER HELPER

    public void addDriverDetails() {

        driver.findElement(By.id("driverId"))
                .sendKeys("D101");

        driver.findElement(By.id("driverName"))
                .sendKeys("Amit Kumar");

        driver.findElement(By.id("driverContact"))
                .sendKeys("9876543211");

        driver.findElement(By.id("vehicleNumber"))
                .sendKeys("MH02AB1234");

        driver.findElement(By.id("addDriver")).click();

        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.id("driverMessage"),
                "Driver added successfully"));

    }


    // 1. VERIFY TITLE AND TEXT

    @Test(priority = 1)
    public void verifyTitleAndText() {

        Assert.assertEquals(
                driver.getTitle(),
                "Logistics Management System");

        String heading = driver.findElement(
                By.tagName("h2")).getText();

        Assert.assertEquals(
                heading,
                "Logistics Management Login");

        pause();

    }


    // 2. INVALID LOGIN

    @Test(priority = 2)
    public void invalidLoginTest() {

        driver.findElement(By.id("username"))
                .sendKeys("wrong");

        pause();

        driver.findElement(By.id("password"))
                .sendKeys("wrong");

        pause();

        // BUTTON CLICK

        driver.findElement(By.id("loginBtn")).click();

        pause();

        String error = driver.findElement(
                By.id("loginError")).getText();

        Assert.assertEquals(
                error,
                "Invalid Username or Password");

    }


    // 3. VALID LOGIN AND KEYBOARD ACTIONS

    @Test(priority = 3)
    public void loginAndKeyboardTest() {

        driver.findElement(By.id("username"))
                .sendKeys("wrong");

        pause();

        // CTRL + A

        driver.findElement(By.id("username"))
                .sendKeys(Keys.chord(Keys.CONTROL, "a"));

        pause();

        driver.findElement(By.id("username"))
                .sendKeys("admin");

        pause();

        driver.findElement(By.id("password"))
                .sendKeys("admin123");

        pause();

        // ENTER KEY

        driver.findElement(By.id("password"))
                .sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("dashboard")));

        Assert.assertTrue(
                driver.findElement(By.id("dashboard")).isDisplayed());

        pause();

    }


    // 4. SHIPMENT TEXT AND CHECKBOX TEST

    @Test(priority = 4)
    public void shipmentTest() {

        validLogin();

        driver.findElement(By.id("shipmentId"))
                .sendKeys("S101");

        pause();

        driver.findElement(By.id("customerName"))
                .sendKeys("Rahul Sharma");

        pause();

        Assert.assertEquals(
                driver.findElement(By.id("customerName"))
                        .getAttribute("value"),
                "Rahul Sharma");

        driver.findElement(By.id("contactNumber"))
                .sendKeys("9876543210");

        driver.findElement(By.id("pickupLocation"))
                .sendKeys("Mumbai");

        driver.findElement(By.id("destination"))
                .sendKeys("Pune");

        driver.findElement(By.id("shipmentDate"))
                .sendKeys("2026-12-18");

        // DROPDOWN

        Select packageType = new Select(
                driver.findElement(By.id("packageType")));

        packageType.selectByVisibleText("Electronics");

        pause();

        // CHECKBOX

        driver.findElement(By.id("fragile")).click();

        Assert.assertTrue(
                driver.findElement(By.id("fragile")).isSelected());

        pause();

        // ADD SHIPMENT

        driver.findElement(By.id("addShipment")).click();

        pause();

        String result = driver.findElement(
                By.id("shipmentMessage")).getText();

        Assert.assertEquals(
                result,
                "Shipment added successfully!");

    }


    // 5. DRIVER MANAGEMENT TEST

    @Test(priority = 5)
    public void driverTest() {

        validLogin();

        addDriverDetails();

        String result = driver.findElement(
                By.id("driverMessage")).getText();

        Assert.assertEquals(
                result,
                "Driver added successfully!");

        Assert.assertTrue(
                driver.findElement(By.id("driverList"))
                        .getText().contains("Amit Kumar"));

        pause();

    }


    // 6. DRIVER ASSIGNMENT TEST

    @Test(priority = 6)
    public void driverAssignmentTest() {

        validLogin();

        addShipmentDetails();

        addDriverDetails();

        // SELECT SHIPMENT

        Select shipment = new Select(
                driver.findElement(By.id("assignShipment")));

        shipment.selectByVisibleText("S101");

        pause();

        // SELECT DRIVER

        Select driverSelect = new Select(
                driver.findElement(By.id("assignDriver")));

        driverSelect.selectByVisibleText("D101");

        pause();

        // ASSIGN DRIVER

        driver.findElement(By.id("assignDriverBtn")).click();

        pause();

        String result = driver.findElement(
                By.id("assignMessage")).getText();

        Assert.assertTrue(
                result.contains("assigned successfully"));

    }


    // 7. SHIPMENT TRACKING TEST

    @Test(priority = 7)
    public void shipmentTrackingTest() {

        validLogin();

        addShipmentDetails();

        addDriverDetails();

        // ASSIGN DRIVER

        new Select(driver.findElement(By.id("assignShipment")))
                .selectByVisibleText("S101");

        new Select(driver.findElement(By.id("assignDriver")))
                .selectByVisibleText("D101");

        driver.findElement(By.id("assignDriverBtn")).click();

        pause();

        // TRACK SHIPMENT

        driver.findElement(By.id("trackShipmentId"))
                .sendKeys("S101");

        driver.findElement(By.id("trackBtn")).click();

        pause();

        Assert.assertTrue(
                driver.findElement(By.id("trackingMessage"))
                        .getText().contains("found successfully"));

        Assert.assertTrue(
                driver.findElement(By.id("trackCustomer"))
                        .getText().contains("Rahul Sharma"));

        // UPDATE STATUS

        Select status = new Select(
                driver.findElement(By.id("orderStatus")));

        status.selectByVisibleText("In Transit");

        pause();

        driver.findElement(By.id("updateDelivery")).click();

        pause();

        Assert.assertTrue(
                driver.findElement(By.id("deliveryMessage"))
                        .getText().contains("In Transit"));

        // UPDATE TO DELIVERED

        status.selectByVisibleText("Delivered");

        driver.findElement(By.id("updateDelivery")).click();

        pause();

        Assert.assertTrue(
                driver.findElement(By.id("deliveryMessage"))
                        .getText().contains("Delivered"));

    }


    // 8. PAYMENT AND RECEIPT TEST

    @Test(priority = 8)
    public void paymentTest() {

        validLogin();

        driver.findElement(By.id("paymentId"))
                .sendKeys("P101");

        pause();

        driver.findElement(By.id("paymentShipmentId"))
                .sendKeys("S101");

        driver.findElement(By.id("paymentCustomer"))
                .sendKeys("Rahul Sharma");

        driver.findElement(By.id("amount"))
                .sendKeys("5000");

        // PAYMENT DROPDOWN

        Select method = new Select(
                driver.findElement(By.id("paymentMethod")));

        method.selectByVisibleText("GPay");

        pause();

        // ADD PAYMENT

        driver.findElement(By.id("addPayment")).click();

        pause();

        Assert.assertEquals(
                driver.findElement(By.id("paymentMessage"))
                        .getText(),
                "Payment added successfully!");

        // MARK SUCCESSFUL

        driver.findElement(By.id("successfulBtn")).click();

        pause();

        Assert.assertEquals(
                driver.findElement(By.id("paymentMessage"))
                        .getText(),
                "Payment Successful!");

        // GENERATE RECEIPT

        driver.findElement(By.id("receiptBtn")).click();

        pause();

        Assert.assertTrue(
                driver.findElement(By.id("receipt"))
                        .isDisplayed());

        Assert.assertTrue(
                driver.findElement(By.id("receiptId"))
                        .getText().contains("P101"));

        Assert.assertTrue(
                driver.findElement(By.id("receiptStatus"))
                        .getText().contains("Successful"));

    }


    // 9. REPORT GENERATION TEST

    @Test(priority = 9)
    public void reportTest() {

        validLogin();

        addShipmentDetails();

        addDriverDetails();

        driver.findElement(By.id("generateReport")).click();

        pause();

        Assert.assertTrue(
                driver.findElement(By.id("reportShipments"))
                        .getText().contains("1"));

        Assert.assertTrue(
                driver.findElement(By.id("reportDrivers"))
                        .getText().contains("1"));

    }


    // 10. NAVIGATION TEST - BACK, FORWARD AND REFRESH

    @Test(priority = 10)
    public void navigationTest() {

        validLogin();

        // OPEN HELP PAGE

        driver.findElement(By.id("helpPageBtn")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("helpPage")));

        pause();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("#help"));

        // BACK

        driver.navigate().back();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("dashboard")));

        pause();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("#home"));

        // FORWARD

        driver.navigate().forward();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("helpPage")));

        pause();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("#help"));

        // REFRESH

        driver.navigate().refresh();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("helpPage")));

        pause();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("#help"));

    }


    // 11. MANAGE WINDOW AND COOKIES

    @Test(priority = 11)
    public void manageTest() {

        // MAXIMIZE WINDOW

        driver.manage().window().maximize();

        pause();

        Assert.assertTrue(
                driver.manage().window().getSize().getWidth() > 0);

        // DELETE COOKIES

        driver.manage().deleteAllCookies();

        pause();

        Assert.assertTrue(
                driver.manage().getCookies().isEmpty());

    }


    // 12. WINDOW HANDLING TEST

    @Test(priority = 12)
    public void windowHandlingTest() {

        validLogin();

        String parentWindow = driver.getWindowHandle();

        // OPEN NEW WINDOW

        driver.findElement(By.id("openWindowBtn")).click();

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        Set<String> allWindows = driver.getWindowHandles();

        Assert.assertEquals(allWindows.size(), 2);

        // SWITCH TO CHILD WINDOW

        for (String window : allWindows) {

            if (!window.equals(parentWindow)) {

                driver.switchTo().window(window);

                break;

            }

        }

        wait.until(ExpectedConditions.titleIs(
                "Logistics Help Window"));

        pause();

        Assert.assertEquals(
                driver.getTitle(),
                "Logistics Help Window");

        String heading = driver.findElement(
                By.id("helpTitle")).getText();

        Assert.assertEquals(
                heading,
                "Logistics Help Window");

        // CLOSE CHILD WINDOW

        driver.close();

        pause();

        // SWITCH BACK TO PARENT WINDOW

        driver.switchTo().window(parentWindow);

        Assert.assertTrue(
                driver.findElement(By.id("dashboard")).isDisplayed());

    }


    // 13. LOGOUT TEST

    @Test(priority = 13)
    public void logoutTest() {

        validLogin();

        driver.findElement(By.id("logoutBtn")).click();

        pause();

        Assert.assertTrue(
                driver.findElement(By.id("login")).isDisplayed());

        Assert.assertTrue(
                driver.findElement(By.id("username")).isDisplayed());

    }


    // AFTER EACH TEST

    @AfterMethod
    public void tearDown() {

        if (driver != null) {

            pause();

            driver.quit();

        }

    }

}