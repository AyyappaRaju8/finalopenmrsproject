package com.hospital.stepdefinitions;

import com.hospital.pageobjects.ManageAppointmentBlocksPage;
import com.hospital.pageobjects.ManageAppointmentBlocksPage.ElementNotClickableException;
import com.hospital.utils.ExcelUtils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import io.cucumber.java.en.*;

import static org.junit.Assert.assertFalse;
import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

import org.junit.Assert;

public class AppointmentBlockSteps {
    WebDriver driver;
    ManageAppointmentBlocksPage manageAppointmentBlocksPage;

    @Given("the user is on the login page {string}")
    public void the_user_is_on_the_login_page(String url) {
        driver = new ChromeDriver();
        driver.get(url);
        manageAppointmentBlocksPage = new ManageAppointmentBlocksPage(driver);
    }

    @When("the user enters username {string} and password {string}")
    public void the_user_enters_username_and_password(String username, String password) {
        manageAppointmentBlocksPage.enterUsername();
        manageAppointmentBlocksPage.enterPassword();
    }

    @And("the user selects the location {string}")
    public void the_user_selects_the_location(String location) {
        manageAppointmentBlocksPage.selectLocation();
    }

    @And("the user clicks the login button")
    public void the_user_clicks_the_login_button() {
        manageAppointmentBlocksPage.clickLoginButton();
    }

    @Then("the user should be logged in successfully")
    public void the_user_should_be_logged_in_successfully() {
        Assert.assertTrue("Login was successful", manageAppointmentBlocksPage.loginTitle.getText().contains("Logged"));
    }

    @When("the user clicks on the {string} menu")
    public void the_user_clicks_on_the_menu(String menu) {
        manageAppointmentBlocksPage.selectAppointmentScheduling();
    }

    @And("the user navigates to the {string} page")
    public void the_user_navigates_to_the_page(String page) {
        manageAppointmentBlocksPage.manageAppointmentBlocksMenu.click();
    }

    @Then("the {string} page should be displayed")
    public void the_page_should_be_displayed(String page) {
        Boolean result1 = manageAppointmentBlocksPage.isAppointmentSchedulingTextPresent();
        Assert.assertTrue("Appointment Scheduling text is not present", result1);
    }

    @Given("the user is on the {string} page")
    public void the_user_is_on_the_page(String page) {
        Boolean result2 = manageAppointmentBlocksPage.isAppointmentSchedulingProviderBlockTextPresent();
        Assert.assertTrue("Appointment Scheduling Provider Block text is not present", result2);
    }
    //Secario2
    @When("the user clicks on {string}")
    public void the_user_clicks_on(String buttonName) {
        manageAppointmentBlocksPage.clickOnServicesTypes();
    }

    @Then("the calendar slots for the selected service should be displayed")
    public void the_calendar_slots_for_the_selected_service_should_be_displayed() {
        Assert.assertTrue(manageAppointmentBlocksPage.isCalendarPresent());
    }

    @When("the user selects the service {string}")
    public void the_user_selects_the_service(String serviceName) throws InterruptedException {
        manageAppointmentBlocksPage.selectingServiceTypes1();
    }

    @Then("the service {string} should be selected")
    public void the_service_should_be_selected(String serviceName) {
        Assert.assertTrue(manageAppointmentBlocksPage.isServiceSelected());
    }

    @When("the user clicks the close button")
    public void the_user_clicks_the_close_button() throws InterruptedException {
        manageAppointmentBlocksPage.onClickcloseButton();
    }

    @Then("the dialog should close")
    public void the_dialog_should_close() throws InterruptedException {
        Assert.assertFalse(manageAppointmentBlocksPage.isserviceSelectionTabPresent());
    }

     //New scenario step definitions secanrio 3
    @When("the user clicks on the {string} tab")
    public void the_user_clicks_on_the_tab(String tabName) {
        manageAppointmentBlocksPage.clickMontTab();
    }

    @And("the user selects a present or future date on the calendar")
    public void the_user_selects_a_present_or_future_date_on_the_calendar() {
        manageAppointmentBlocksPage.selectPresentOrFutureDate();
    }

    @And("the user selects the service {string} and clicks the close button")
    public void the_user_selects_the_service_and_clicks_the_close_button(String serviceName) throws InterruptedException {
//    	manageAppointmentBlocksPage.clickOnServicesTypes();
//    	manageAppointmentBlocksPage.selectingServiceTypes();
//    	manageAppointmentBlocksPage.onClickcloseButton();
    	Thread.sleep(5000);
    	manageAppointmentBlocksPage.selectSecondOption();
    	Thread.sleep(5000);
    	manageAppointmentBlocksPage.clickOnServicesTypes();
    	Thread.sleep(5000);
    	manageAppointmentBlocksPage.selectingServiceTypes1();
    	//Thread.sleep(5000);
    	manageAppointmentBlocksPage.onClickcloseButton();
    }

//    @And("the user selects a valid time slot with start time {string} and end time {string}")
//    public void the_user_selects_a_valid_time_slot_with_start_time_and_end_time() throws IOException {
//        ExcelUtils.setExcelFile();
//        String startTime = ExcelUtils.getCellData(1, 0);
//        String endTime = ExcelUtils.getCellData(1, 1);
//        manageAppointmentBlocksPage.selectTimeSlot(startTime, endTime);
//    }
    @And("the user selects a valid time slot with start time {string} and end time {string}")
    public void the_user_selects_a_valid_time_slot_with_start_time_and_end_time(String startTime, String endTime) throws IOException {
        ExcelUtils.setExcelFile();
        // Fetching data from Excel
        String excelStartTimeHour = ExcelUtils.getCellData(1, 0);
        String excelStartTimeMin = ExcelUtils.getCellData(1, 1);
        String excelEndTimeHour = ExcelUtils.getCellData(1, 2);
        String excelEndTimeMin = ExcelUtils.getCellData(1, 3);
        manageAppointmentBlocksPage.selectTimeSlot(excelStartTimeHour, excelStartTimeMin, excelEndTimeHour, excelEndTimeMin);
    }



    @And("the user clicks the save button")
    public void the_user_clicks_the_save_button() throws ElementNotClickableException, TimeoutException {
        manageAppointmentBlocksPage.clickSaveButton(driver);
    }


    @Then("the appointment block should be created successfully")
    public void the_appointment_block_should_be_created_successfully() {
        Assert.assertTrue(manageAppointmentBlocksPage.isAppointmentBlockCreated());
    }
    //New scenario step definitions secanrio 4
    
//    @When("the user clicks on the {string} tab")
//    public void the_user_clicks_on_the_tab(String tabName) {
//        manageAppointmentBlocksPage.clickMontTab();
//    }
//    @And("the user selects a present or future date on the calendar")
//    public void the_user_selects_a_present_or_future_date_on_the_calendar() {
//        manageAppointmentBlocksPage.selectPresentOrFutureDate();
//    }
    //And the user selects a present or future date on the calendar
    //And the user selects the service "Neurology" and clicks the close button
    //ALL four in secoanrio 4 do last two steps
    @When("the user selects an invalid time slot with start time {string} and end time {string}")
    public void the_user_selects_an_invalid_time_slot_with_start_time_and_end_time(String string, String string2) throws IOException{
        ExcelUtils.setExcelFile1();
        // Fetching data from Excel
        String excelStartTimeHour = ExcelUtils.getCellData(1, 0);
        String excelStartTimeMin = ExcelUtils.getCellData(1, 1);
        String excelEndTimeHour = ExcelUtils.getCellData(1, 2);
        String excelEndTimeMin = ExcelUtils.getCellData(1, 3);
        manageAppointmentBlocksPage.selectTimeSlot(excelStartTimeHour, excelStartTimeMin, excelEndTimeHour, excelEndTimeMin);
    }
    
    @Then("the user should not be able to click the save button and the appointment block should not be created")
    public void the_user_should_not_be_able_to_click_the_save_button_and_the_appointment_block_should_not_be_created() throws ElementNotClickableException, TimeoutException {
    	manageAppointmentBlocksPage.clickSaveButton(driver);
    	Assert.assertTrue(manageAppointmentBlocksPage.isErrorMessageDisplayed());
    }
    //secario 5
 //   @When("^the user selects a date from the past \"([^\"]*)\"$")
//    public void the_user_selects_a_date_from_the_past(String date) throws IOException {
        // Retrieve the past date from Excel
//    	ExcelUtils.setExcelFile1();
//        String pastDate = ExcelUtils.getCellData(4, 0);
//        System.out.println("this is date from xl"+pastDate);

        // Pass the retrieved date to the Page Factory method
  ///     manageAppointmentBlocksPage.clickOnPastDate();
 //   }
    @When("^the user selects a date from the past \"([^\"]*)\"$")
    public void the_user_selects_a_date_from_the_past(String date) throws IOException {
        // Retrieve the past date and text value from Excel
        ExcelUtils.setExcelFile1();
        String excelDate = ExcelUtils.getCellData(4, 0);
        String excelText = ExcelUtils.getCellData(4, 1);
        String result = String.valueOf((int) Double.parseDouble(excelText));
        System.out.println("Date from Excel: " + excelDate);
        System.out.println("Text from Excel: " + result);

        // Convert the date to the required format using the Page Factory method
       // String pastDate = ManageAppointmentBlocksPage.(excelDate);

        // Pass the converted date and text to the Page Factory method
        manageAppointmentBlocksPage.clickOnPastDate(excelDate, result);
    }





    
	@Then("^the user should not be able to select the past date for booking$")
    public void the_user_should_not_be_able_to_select_the_past_date_for_booking() {
        // Your logic here
    	Assert.fail("manually fail");
    }
    

    
    
}
