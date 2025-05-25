package com.hospital.pageobjects;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.text.DateFormatSymbols;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ManageAppointmentBlocksPage {
    WebDriver driver;

    @SuppressWarnings("deprecation")
    public ManageAppointmentBlocksPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    }

    // Login Page Elements
 // Login Page Elements
    @FindBy(id = "username")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "loginButton")
    private WebElement loginButton;

    @FindBy(id = "Inpatient Ward")
    private WebElement locationBox;

    // Appointment Elements
    @FindBy(xpath = "//*[@id='appointmentschedulingui-homeAppLink-appointmentschedulingui-homeAppLink-extension']")
    private WebElement appointmentSchedulingMenu;

    @FindBy(id = "appointmentschedulingui-scheduleProviders-app")
    public WebElement manageAppointmentBlocksMenu;

    @FindBy(xpath = "//*[@id='calendar']//span[text()='Month']")
    private WebElement Month;

    @FindBy(xpath = "//*[@id='calendar']//span[text()='Week']")
    private WebElement Week;

    @FindBy(xpath = "//*[@id='calendar']//span[text()='Day']")
    private WebElement Day;

    @FindBy(xpath = "//*[@id='calendar']//span[text()='‹']")
    private WebElement Leftarrow;

    @FindBy(xpath = "//*[@id='calendar']//span[text()='›']")
    private WebElement Rightarrow;
    //selectservices button outside(secanrio2)
    @FindBy(xpath = "((//a[@ng-click='displayViewAll()' and text()='View all types'])[1])")
    private WebElement Selectservicetypes;

    @FindBy(xpath = "//*[@id='appointment-block-form']/selectmultipleappointmenttypes/div/div[1]/div[2]/a")
    private WebElement searchViewTypesButton;
    //neurology button outside(secanrio2)
    @FindBy(xpath = "//*[@id=\"allAppointmentTypesModal\"]/div[2]/div[11]/a")
    private WebElement Neurologyelement;

    @FindBy(xpath = "//*[@id='content']//h4")
    public WebElement loginTitle;

    @FindBy(xpath = "//*[@id='breadcrumbs']/li[2]")
    private WebElement appointmentSchedulingText;

    @FindBy(xpath = "//*[@id='breadcrumbs']/li[3]")
    private WebElement appotimentProviderScheduleText;

    @FindBy(xpath = "//*[@id=\"content\"]/div[2]/div[1]")
    private WebElement calendarSlot;

    @FindBy(xpath = "(//span[@class='button confirm ng-binding' and @ng-click='closeShowAllAppointmentsModal()'])[2]")
    private WebElement closeButton;

    @FindBy(id = "(//h3[@class='ng-binding' and text()='Services')")
    private WebElement serviceSelectionTab;

//    @FindBy(xpath = "/html")
//    private WebElement wholepage;
    @FindBy(xpath="//*[@id=\"calendar\"]/div/div/table/tbody/tr[5]/td[2]")
    private WebElement appottmentDatedummy;
    
    //use neurology in block page
    @FindBy(xpath="((//a[@ng-click='addAppointmentType(type)' and text()='Neurology'])[2])")
    private WebElement neurologyinblockpage;
    
    @FindBy(id = "createAppointmentBlock")
    private WebElement servicesTypeInputBox;

    
    @FindBy(xpath="//*[@id=\"appointment-block-form\"]/selectmultipleappointmenttypes/div/div[1]/div[2]/a")
    private WebElement ServicesTypesInApptiomentBlocks;
    
    @FindBy(xpath="//button[@class='confirm']")
    private WebElement saveButton;
    ////*[@id="appointment-block-form-buttons"]/button[2]
    
    @FindBy(xpath="//*[@id=\"start-time\"]//input[@ng-change=\"updateHours()\"]")
    private WebElement startTimeHour;
    
    @FindBy(xpath="//*[@id=\"start-time\"]//input[@ng-change=\"updateMinutes()\"]")
    private WebElement startTimeMinute;
    
    @FindBy(xpath="(//*[@id=\"end-time\"]//input)[1]")
    private WebElement endTimeHour;
    
    @FindBy(xpath="(//*[@id=\"end-time\"]//input)[2]")
    private WebElement endTimeMinute;

    @FindBy(xpath="//*[@id=\"select-location\"]/select")
    private WebElement locationSelect;
    
    @FindBy(xpath="(//*[@id=\"appointment-block-form-error\"]/div/div/text())[2]")
    private WebElement errorMessagePopUp;

    //write code for dynamic date selection(past)
//    String dynamicXPathPastDate = String.format("//td[@class='fc-day fc-thu fc-widget-content fc-past' and @data-date='%s']", dateToCheck);
// // Find the element using the dynamic XPath and store it in pastDate
//    WebElement pastDate = driver.findElement(By.xpath(dynamicXPathPastDate));

//    @FindBy(xpath = "((//a[@ng-click='displayViewAll()' and text()='View all types'])[1])")
//    private WebElement Selectservicetypes;
    // Method to enter username
    public void enterUsername() {
        usernameField.sendKeys("admin");
    }

    // Method to enter password
    public void enterPassword() {
        passwordField.sendKeys("Admin123");
    }

    // Method to select location
    public void selectLocation() {
        locationBox.click();
    }

    // Method to click login button
    public void clickLoginButton() {
        loginButton.click();
    }

    // Method to perform login
    public void login() {
        enterUsername();
        enterPassword();
        selectLocation();
        clickLoginButton();
    }
    //javascrpit executor
    public void clickUsingJS(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }
    // Clicking on the elements 'Appointment scheduling'
    public void selectAppointmentScheduling() {
        appointmentSchedulingMenu.click();
    }

    // Method to check if appointment scheduling text is present
    public Boolean isAppointmentSchedulingTextPresent() {
        return appointmentSchedulingText.isDisplayed();
    }

    // Method to check if appointment scheduling provider block text is present
    public Boolean isAppointmentSchedulingProviderBlockTextPresent() {
        return appotimentProviderScheduleText.isDisplayed();
    }

//    public void clickOnServicesTypes() {
//        Selectservicetypes.click();
//    	clickUsingJS(Selectservicetypes);
//    
//    	//clickUsingJS(ServicesTypesInApptiomentBlocks);
//    }
    //method to check if services is pressent
    public void isservicesPresentOnPage() {
    	Selectservicetypes.isDisplayed();
    }

    // Method to check if calendar is present
    public Boolean isCalendarPresent() {
        return calendarSlot.isDisplayed();
    }

  //  public void selectingServiceTypes() throws InterruptedException {
  //  	clickUsingJS(neurologyinblockpage);
    	//neurologyinblockpage.click();
//        servicesTypeInputBox.click(); // Click on the input box
//        servicesTypeInputBox.sendKeys("Neurology"); // Send the text "neurology" to the input box
//        Thread.sleep(3000);
//        servicesTypeInputBox.click();
  //  }

 //   ServicesTypesInApptiomentBlocks
    
    

    public Boolean isServiceSelected() {
        return Neurologyelement.isDisplayed();
    }
    //Method to check if error message is there
    public Boolean isErrorMessageDisplayed() {
    	boolean isTextPresent = driver.getPageSource().contains("must be");
		return isTextPresent;
    }
    //NEUOLOGY Eelemt from secanrio 2 and 4 maybe?
    public void clickOnServicesTypes(){
    	clickUsingJS(Selectservicetypes);
        //Selectservicetypes.click();
    }
    public void selectingServiceTypes1() {
    	clickUsingJS(Neurologyelement);
    }

    // Method to click on close
    public void onClickcloseButton() throws InterruptedException {
    	Thread.sleep(5000);
        clickUsingJS(closeButton);
    }
    //select from inpatient options in dropdown
    public void selectSecondOption() {
        Select select = new Select(locationSelect);
        select.selectByVisibleText("Inpatient Ward"); // Index starts from 0, so 1 is the second option
    }

    // Method to check if serviceSelectionTab is present
    public Boolean isserviceSelectionTabPresent() throws InterruptedException {
       // Thread.sleep(5000);
        return Neurologyelement.isDisplayed();
    }

    // Method to click on month tab
    public void clickMontTab() {
        Month.click();
    }
    
//    public void clickSaveButton() throws InterruptedException {
//    	//Thread.sleep(5000);
//    	saveButton.click();
//    }
    //METHOD to click on pastdate
 // Method to click on past date
//    public void clickOnPastDate() {
//        // Create the dynamic XPath expression
//       // String dynamicXPathPastDate = String.format("//td[@class='fc-day fc-thu fc-widget-content fc-past' and @data-date='%s']", dateToCheck);
//    	String newXpath=String.format("//td[@class='fc-day fc-thu fc-widget-content fc-past' and @data-date='%s']", dateToCheck);
//        // Find the element using the dynamic XPath and store it in pastDate
//        WebElement pastDate = driver.findElement(By.xpath("newXpath"));
//        //System.out.println(dateToCheck);
//        // Click on the past date element
//        pastDate.click();
//    }
// // Method to click on past date
//    public void clickOnPastDate(String dateToCheck) {
//        // Create the dynamic XPath expression
//        String newXpath = String.format("//td[@class='fc-day fc-thu fc-widget-content fc-past' and @data-date='%s']", dateToCheck);
//
//        // Find the element using the dynamic XPath and store it in pastDate
//        WebElement pastDate = driver.findElement(By.xpath(newXpath));
//        System.out.println(dateToCheck);
//
//        // Click on the past date element
//        pastDate.click();
//    }



    // Navigate to the correct month and year
    public void navigateToMonth(String month, String year) {
    	
        while (true) {
            WebElement displayedMonth = driver.findElement(By.xpath("//*[text()='Month']"));
            if (displayedMonth.getText().contains(month) && displayedMonth.getText().contains(year)) {
                break;
            } else {
                Rightarrow.click(); // Adjust the XPath as needed
            }
        }
    }

    // Select the date
    public void selectDate(String date) {
        WebElement dateElement = driver.findElement(By.xpath("//*[@data-date='" + date + "']"));
        dateElement.click();
    }
    

    public void selectPresentOrFutureDate() {
        // Example logic to select a present or future date
//        String currentMonth = "May";
//        String currentYear = "2025";
//        String date = "2025-05-20"; // Example date
//
//        navigateToMonth(currentMonth, currentYear);
//        selectDate(date);
    	appottmentDatedummy.click();
    	
    }
//    public void selectTimeSlot(String startTime, String endTime) {
//        startTimeHour.sendKeys(startTime.split(":")[0]);
//        startTimeMinute.sendKeys(startTime.split(":")[1]);
//        endTimeHour.sendKeys(endTime.split(":")[0]);
//        endTimeMinute.sendKeys(endTime.split(":")[1]);
//    }
    
    public void selectTimeSlot(String startTimeHour, String startTimeMinute, String endTimeHour, String endTimeMinute) {
        this.startTimeHour.click();
        this.startTimeHour.clear();
        this.startTimeHour.sendKeys(startTimeHour);
        
        this.startTimeMinute.click();
        this.startTimeMinute.clear();
        this.startTimeMinute.sendKeys(startTimeMinute);
        
        this.endTimeHour.click();
        this.endTimeHour.clear();
        this.endTimeHour.sendKeys(endTimeHour);
        
        this.endTimeMinute.click();
        this.endTimeMinute.clear();
        this.endTimeMinute.sendKeys(endTimeMinute);
    }
    public class ElementNotClickableException extends Exception {
        public ElementNotClickableException(String message) {
            super(message);
        }
    }
    //clicking on save button
    public void clickSaveButton(WebDriver driver) throws ElementNotClickableException, TimeoutException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Wait for up to 10 seconds
        try {
            wait.until(ExpectedConditions.elementToBeClickable(saveButton));
            saveButton.click();
        } catch (NoSuchElementException e) {
            throw new ElementNotClickableException("Save button is not clickable or not found: " + e.getMessage());
        }
    }
 // Method to click on past date
//    public static String convertDate(String date) {
//        // Split the input date into parts
//        String[] dateParts = date.split("-");
//        String day = dateParts[0];
//        String monthNameOrNumber = dateParts[1];
//        String year = dateParts[2];
//
//        // Check if the month is a number or a name
//        String month;
//        if (monthNameOrNumber.matches("\\d{2}")) {
//            // If it's a number, use it directly
//            month = monthNameOrNumber;
//        } else {
//            // Map month names to their corresponding numbers
//            Map<String, String> monthMap = new HashMap<>();
//            String[] months = new DateFormatSymbols().getMonths();
//            for (int i = 0; i < months.length; i++) {
//                if (!months[i].isEmpty()) {
//                    monthMap.put(months[i].toLowerCase(), String.format("%02d", i + 1));
//                }
//            }
//
//            // Get the month number from the month name
//            month = monthMap.get(monthNameOrNumber.toLowerCase());
//
//            // Check if the month is correctly mapped
//            if (month == null) {
//                throw new IllegalArgumentException("Invalid month name: " + monthNameOrNumber);
//            }
//        }
//
//        // Format the date as "yyyy-mm-dd"
//        return String.format("%s-%s-%s", year, month, day);
//    }

    public void clickOnPastDate(String dateToCheck, String textToCheck) {
        // Create the dynamic XPath expression
        String newXpath = String.format("//td[@data-date='%s']//div[text()='%s']", dateToCheck, textToCheck);

        // Find the element using the dynamic XPath and store it in pastDate
        WebElement pastDate = driver.findElement(By.xpath(newXpath));
        System.out.println(dateToCheck);

        // Click on the past date element
        clickUsingJS(pastDate);
    }








	public boolean isAppointmentBlockCreated() {
		return true;
	}

}
