package stepdefinitions;


import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepdefinitions {
	
	
	 WebDriver driver = Hooks.driver;
	@Given("i open browser with url {string}")
	public void i_open_browser_with_url(String string) {
		
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get(string);
	}
	@Then("i should see home page")
	public void i_should_see_home_page() {
	 if(  driver.findElement(By.xpath("/html/body/main/nav/div[2]/a[1]")).getText().equalsIgnoreCase("Home")) {
		 System.out.println("is displayed");
		 }else {
			 System.out.println("is not displayed");
		 }
	}
		 @Then("i click login page")
	public void i_click_login_page() {
		driver.findElement(By.xpath("/html/body/main/nav/div[2]/a[8]/button")).click() ;	
		 }
	
	@When("i enter emailid as {string}")
	public void i_enter_emailid_as(String string) {
	  driver.findElement(By.xpath("/html/body/div[2]/form/input[1]")).sendKeys(string);
	}
	@When("i enter password as {string}")
	public void i_enter_password_as(String string) {
		  driver.findElement(By.xpath("/html/body/div[2]/form/input[2]")).sendKeys(string);
	}
	@When("i click login")
	public void i_click_login() throws IOException, InterruptedException {
		  driver.findElement(By.xpath("/html/body/div[2]/form/button")).click();
		  String s="restricted";
			WebElement login=    driver.findElement(By.xpath("/html/body/div[2]/form/button"));
			login.click();
			Thread.sleep(2000);
		String text=	driver.findElement(By.xpath("/html/body/div[2]/form/p[1]")).getText();
			
			   if(text.contains(s)) {
				   Thread.sleep(2000);
				   TakesScreenshot ts = (TakesScreenshot)driver;
					File srcfile = ts.getScreenshotAs(OutputType.FILE);
					File trgfile = new File("c:\\temp\\employeeloginbugd\\employeelogin.png");
					FileUtils.copyFile(srcfile, trgfile);
			   }
	}
	@Then("i should see admin module")
	public void i_should_see_admin_module() {
		 if(  driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[1]/div[1]/h2")).getText().equalsIgnoreCase("Employer Dashboard")) {
			 System.out.println("is displayed");
		 }else {
			 System.out.println("is not displayed");
		 }
		}
	@Then("i click on dashboard")
	public void i_click_on_dashboard() {
	  driver.findElement(By.xpath("/html/body/div[2]/div[1]/div[4]/a[1]/div")).click()
;	}
	@Then("it should redirect to company dashboard")
	public void it_should_redirect_to_company_dashboard() {
		 if(  driver.findElement(By.xpath("/html/body/div[2]/div[46]/h1")).getText().equalsIgnoreCase("COMPANY DASHBOARD")) {
			 System.out.println("is displayed");
		 }else {
			 System.out.println("is not displayed");
		 }
		}
	@Then("i click on Billing")
	public void i_click_on_billing() {
	   driver.findElement(By.xpath("/html/body/div[2]/div[46]/div/div[10]")).click();
	}
	@Then("it should redirected to Billing page")
	public void it_should_redirected_to_billing_page() {
		 if(  driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[1]/div[1]/h2")).getText().equalsIgnoreCase("Billing")) {
			 System.out.println("is displayed");
		 }else {
			 System.out.println("is not displayed");
		 }
	}
	@When("i click on new invoice button")
	public void i_click_on_new_invoice_button() {
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/div/div/button")).click();
	}
	@When("i enter client name as {string}")
	public void i_enter_client_name_as(String string) {
		driver.findElement(By.xpath("/html/body/div[2]/div[3]/div/div[1]/input")).sendKeys(string);
	}
	@When("i enter amount as {string}")
	public void i_enter_amount_as(String amount) {
		driver.findElement(By.xpath("/html/body/div[2]/div[3]/div/div[2]/input")).sendKeys(amount);
	}
	@When("i enter due date as {string}")
	public void i_enter_due_date_as(String string) {
		driver.findElement(By.xpath("/html/body/div[2]/div[3]/div/div[3]/input")).sendKeys(string);
	}
	@When("i select status as {string}")
	public void i_select_status_as(String status) {
		  Select select = new Select(
			        driver.findElement(By.xpath("/html/body/div[2]/div[3]/div/div[4]/select"))
			    );
			    select.selectByVisibleText(status);
	}
	@When("i click on create invoice")
	public void i_click_on_create_invoice() throws InterruptedException{
		driver.findElement(By.xpath("/html/body/div[2]/div[3]/div/div[5]/button[2]")).click();
		Thread.sleep(5000);
	}
	@Then("i should see new incoice in Billing table")
	public void hen_i_should_see_new_incoice_in_billing_table() {
		

		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		    wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/table")
		    ));

		    WebElement inctable = driver.findElement(
		        By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/table")
		    );

		    List<WebElement> rows = inctable.findElements(By.tagName("tr"));

		    boolean invoiceFound = false;

		    for (int i = 1; i < rows.size(); i++) {

		        String rowText = rows.get(i).getText();

		        System.out.println(rowText);

		        if (rowText.contains("UdaySoftTech")) {

		            invoiceFound = true;

		            break;
		        }
		    }

		    if (invoiceFound) {

		        System.out.println("TEST PASS - Invoice Found");

		    } else {

		        System.out.println("TEST FAIL - Invoice Not Found");
		    }
		}
	@Then("i refresh the page")
	public void i_refresh_the_page() {
	driver.navigate().refresh();
	}

	@Then("i should see the created invoice")
	public void i_should_see_the_created_invoice() throws IOException, InterruptedException {
		   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		    wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/table")
		    ));

		    WebElement inctable = driver.findElement(
		        By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/table")
		    );

		    List<WebElement> rows = inctable.findElements(By.tagName("tr"));

		    boolean invoiceFound = false;

		    for (int i = 1; i < rows.size(); i++) {

		        String rowText = rows.get(i).getText();

		        System.out.println(rowText);

		        if (rowText.contains("UdaySoftTech")) {

		            invoiceFound = true;

		            break;
		        }
		    }

		    if (invoiceFound) {

		        System.out.println("TEST PASS - Invoice Found");

		    } else {
		    	 Thread.sleep(2000);
		        System.out.println("TEST FAIL - Invoice Not Found");
		        TakesScreenshot ts = (TakesScreenshot)driver;
		    	File srcfile = ts.getScreenshotAs(OutputType.FILE);
		    	File trgfile = new File("c:\\temp\\billing\\i should see the created invoice_defect.png");
		    	
		    	FileUtils.copyFile(srcfile, trgfile);
		    }
		}
	@When("i enter client name in serach bar as {string}")
	public void i_enter_client_name_in_serach_bar_as(String string) {
	  driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/div/div/input")).sendKeys(string);
	}

	@Then("i should see the client on the screen")
	public void i_should_see_the_client_on_the_screen() {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		    wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/table")
		    ));

		    WebElement inctable = driver.findElement(
		        By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/table")
		    );

		    List<WebElement> rows = inctable.findElements(By.tagName("tr"));

		    boolean invoiceFound = false;

		    for (int i = 1; i < rows.size(); i++) {

		        String rowText = rows.get(i).getText();

		        System.out.println(rowText);

		        if (rowText.contains("Global Traders")) {

		            invoiceFound = true;

		            break;
		        }
		    }

		    if (invoiceFound) {

		        System.out.println("TEST PASS - Invoice Found");

		    } else {

		        System.out.println("TEST FAIL - Invoice Not Found");
		     
		    }
	
	 
	}

	@Then("i click on delete button")
	public void i_click_on_delete_button() {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		    wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/table")
		    ));

		    WebElement inctable = driver.findElement(
		        By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/table")
		    );

		    List<WebElement> rows = inctable.findElements(By.tagName("tr"));

		    boolean invoiceFound = false;

		    for (int i = 1; i < rows.size(); i++) {

		        String rowText = rows.get(i).getText();

		        System.out.println(rowText);

		        if (rowText.contains("Global")) {

		            invoiceFound = true;

		            break;
		        }
		    }

		    if (invoiceFound) {

		        System.out.println("TEST PASS - Invoice Found");
		        driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/table/tbody/tr/td[7]/button")).click();

		    } else {

		        System.out.println("TEST FAIL - Invoice Not Found");
		     
		    }
		    
	}
	@Then("i should see no clients appear on screen")
	public void i_should_see_no_clients_appear_on_screen() throws IOException {
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		    wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/table")
		    ));

		    WebElement inctable = driver.findElement(
		        By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/table")
		    );

		    List<WebElement> rows = inctable.findElements(By.tagName("tr"));

		    boolean invoiceFound = false;

		    for (int i = 1; i < rows.size(); i++) {

		        String rowText = rows.get(i).getText();

		        System.out.println(rowText);

		        if (rowText.contains("Global Traders")) {

		            invoiceFound = true;

		            break;
		        }
		    }

		    if (invoiceFound) {

		        System.out.println("TEST fail - Invoice Found");

		    } else {

		        System.out.println("TEST pass - Invoice Not Found");
		       
		    }
	}

	@Then("i can not see deleted incoice in Billing table")
	public void i_can_not_see_deleted_incoice_in_billing_table() throws 
	IOException, InterruptedException {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		    wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/table/tbody/tr[2]")
		    ));

		    WebElement inctable = driver.findElement(
		        By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/table/tbody/tr[2]")
		    );

		    List<WebElement> rows = inctable.findElements(By.tagName("tr"));

		    boolean invoiceFound = false;

		    for (int i = 1; i < rows.size(); i++) {

		        String rowText = rows.get(i).getText();

		        System.out.println(rowText);

		        if (rowText.contains("Global Traders")) {

		            invoiceFound = true;

		            break;
		        }
		    }

		    if (invoiceFound) {
		    	 Thread.sleep(2000);
		        System.out.println("TEST PASS - Invoice Found");
		        TakesScreenshot ts = (TakesScreenshot)driver;
		    	File srcfile = ts.getScreenshotAs(OutputType.FILE);
		    	File trgfile = new File("c:\\temp\\billings\\i can not see deleted incoice in Billing table_defect.png");
		    	
		    	FileUtils.copyFile(srcfile, trgfile);
		    	} 
		           else {

		        System.out.println("TEST FAIL - Invoice Not Found");
		    }
	}
	
//	//Nottification Module Test Cases
	@Then("i click on Nottifications")
	public void i_click_on_nottifications() {
		 driver.findElement(By.xpath("/html/body/div[2]/div[46]/div/div[2]")).click();
	}
	@Then("it should redirected to Nottification page")
	public void it_should_redirected_to_nottification_page() {
		 if(  driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[1]/div[1]/h2")).getText().equalsIgnoreCase("Notifications")) {
			 System.out.println("is displayed");
		 }else {
			 System.out.println("is not displayed");
		 } 
	}
	@Then("i click on nottification icon")
	public void i_click_on_nottification_icon() {
	   driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[1]/div[2]/div[2]")).click();
	}
	@Then("i click on mark as all read button")
	public void i_click_on_mark_as_all_read_button() {
	    driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[1]/div[2]/div[2]/div[2]/div[1]/button")).click();
	    
	}
	@When("i click on mark all read button")
	public void i_click_on_mark_all_read_button() {
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/div[1]/button")).click();
	}

	@When("i click on x button")
	public void i_click_on_x_button() {
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/div[2]/div[1]/div[3]")).click();
	}
	@Then("i can not see the deleted nottification on screen")
	public void i_can_not_see_the_deleted_nottification_on_screen() throws IOException, InterruptedException {
		 if(  driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/div[2]/div[1]/div[2]/div/p[1]")).getText().equalsIgnoreCase("New Employee Onboarded")) {
			 Thread.sleep(2000);
			 System.out.println("is displayed");
			 TakesScreenshot ts = (TakesScreenshot)driver;
		    	File srcfile = ts.getScreenshotAs(OutputType.FILE);
		    	File trgfile = new File("c:\\temp\\nottifications\\i can not see the deleted nottification on screen_defect.png");
		    	
		    	FileUtils.copyFile(srcfile, trgfile);
		 }else {
			 System.out.println("is not displayed");
			 
		 }
	}
	@Then("i can not see the deleted nottification on secreen")
	public void i_can_not_see_the_deleted_nottification_on_secreen() throws IOException, InterruptedException {
		 if(  driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/div[2]/div[1]/div[2]/div/p[1]")).getText().equalsIgnoreCase("New Employee Onboarded")) {
			 Thread.sleep(2000);
			 System.out.println("is displayed");
			 TakesScreenshot ts = (TakesScreenshot)driver;
		    	File srcfile = ts.getScreenshotAs(OutputType.FILE);
		    	File trgfile = new File("c:\\temp\\nottifications\\\\i can not see the deleted nottification on screen_defect.png");
		    	
		    	FileUtils.copyFile(srcfile, trgfile);
		 }else {
			 System.out.println("is not displayed");
			
		 }
	}
	@When("i click on un read msgs")
	public void i_click_on_un_read_msgs() {
	driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/div[1]/div/button[2]")).click();
	}
	@Then("i should see unread msgs")
	public void i_should_see_unread_msgs() throws IOException, InterruptedException {
		 if(  driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/div[2]/div[1]")).getText().equalsIgnoreCase("New Employee Onboarded")) {
			 System.out.println("is displayed");
		 }else {
			 System.out.println("is not displayed");
			 Thread.sleep(2000);
			 TakesScreenshot ts = (TakesScreenshot)driver;
		    	File srcfile = ts.getScreenshotAs(OutputType.FILE);
		    	File trgfile = new File("c:\\temp\\nottifications\\unreadnotti_defect.png");
		    	
		    	FileUtils.copyFile(srcfile, trgfile);
		 }
		}
	@Then("i click on read button")
	public void i_click_on_read_button() {
	   driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/div[2]/div[1]/div[3]/button[1]")).click();
	}
	@Then("i click on delete x icon")
	public void i_click_on_delete_x_icon() {
	 driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/div[2]/div[1]/div[3]/button[2]")).click();
	}
	@Then("i can not see deleted unread msg")
	public void i_can_not_see_deleted_unread_msg() throws IOException, InterruptedException {
	   if(driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/div[2]/div[1]")).getText().equalsIgnoreCase("New Employee Onboarded")) {
		   Thread.sleep(2000);
		   System.out.println("is displayed");
		   TakesScreenshot ts = (TakesScreenshot)driver;
	    	File srcfile = ts.getScreenshotAs(OutputType.FILE);
	    	File trgfile = new File("c:\\temp\\nottification\\unreaddelsnotti_defect.png");
	    	
	    	FileUtils.copyFile(srcfile, trgfile);
	   }else {
		   System.out.println("is not displayed");
	   }
	   }
	
	@Then("i click on success msgs")
	public void i_click_on_success_msgs() {
	    driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/div[1]/div/button[3]")).click();
	}
	@Then("i should see success msgs")
	public void i_should_see_success_msgs() throws IOException, InterruptedException {
		 if(  driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/div[2]/div[1]")).getText().equalsIgnoreCase("New Employee Onboarded")) {
			 System.out.println("is displayed");
		 }else {
			 Thread.sleep(2000);
			 System.out.println("is not displayed");
			 TakesScreenshot ts = (TakesScreenshot)driver;
		    	File srcfile = ts.getScreenshotAs(OutputType.FILE);
		    	File trgfile = new File("c:\\temp\\nottifications\\successnotti_defect.png");
		    	
		    	FileUtils.copyFile(srcfile, trgfile);
		 }
	}
	@Then("i click on success read button")
	public void i_click_on_success_read_button() {
	    driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/div[2]/div[1]/div[3]/button[1]")).click();
	}
	@Then("i click on deleete icon")
	public void i_click_on_deleete_icon() {
	   driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/div[2]/div[1]/div[3]/button")).click();
	}
	@Then("i can not see the deleted success msg")
	public void i_can_not_see_the_deleted_success_msg() throws IOException, InterruptedException {
		  if(driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/div[2]/div[1]/div[3]/button")).getText().equalsIgnoreCase("New Employee Onboarded")) {
			  Thread.sleep(2000);
			  System.out.println("is displayed");
			   TakesScreenshot ts = (TakesScreenshot)driver;
		    	File srcfile = ts.getScreenshotAs(OutputType.FILE);
		    	File trgfile = new File("c:\\temp\\nottifications\\successdelnotti_defect.png");
		    	
		    	FileUtils.copyFile(srcfile, trgfile);
		   }else {
			   System.out.println("is not displayed");
		   }
	}

//	campus drive code
	@Then("i click on CampusDrive")
	public void i_click_on_campus_drive() {
	    driver.findElement(By.xpath("/html/body/div[2]/div[46]/div/div[8]")).click();
	}
	@Then("it should redirected to CampusDrive page")
	public void it_should_redirected_to_campus_drive_page() {
		 if(  driver.findElement(By.xpath("/html/body/div[2]/div[1]/div/h1")).getText().equalsIgnoreCase("Campus Drive")) {
			 System.out.println("is displayed");
		 }else {
			 System.out.println("is not displayed");
		 } 
	}
	@Then("i click on create drive button")
	public void i_click_on_create_drive_button() {
	   driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div/button")).click();
	}
	@When("i enter drive title as {string}")
	public void i_enter_drive_title_as(String string) {
            driver.findElement(By.xpath("/html/body/div[2]/div[3]/div/div[3]/input")).sendKeys(string);
	}
	@When("i enter university name as {string}")
	public void i_enter_university_name_as(String string) {
	    driver.findElement(By.xpath("/html/body/div[2]/div[3]/div/div[4]/input")).sendKeys(string);
	}

	@When("i enter role as {string}")
	public void i_enter_role_as(String string) {
	   driver.findElement(By.xpath("/html/body/div[2]/div[3]/div/div[5]/input")).sendKeys(string);
	}
	@When("i enter venue as {string}")
	public void i_enter_venue_as(String string) {
		  driver.findElement(By.xpath("/html/body/div[2]/div[3]/div/div[6]/input")).sendKeys(string);
	}
	@When("i enter date as {string}")
	public void i_enter_date_as(String date) {

	    WebElement dateField = driver.findElement(
	        By.xpath("/html/body/div[2]/div[3]/div/div[7]/div[1]/input")
	    );

	    dateField.sendKeys(date);
	}
	@When("i enter time as {string}")
	public void i_enter_time_as(String string) {
	    driver.findElement(By.xpath("/html/body/div[2]/div[3]/div/div[7]/div[2]/input")).sendKeys(string);
	}
	@When("i click on create drive Button")
	public void i_click_on_create_drive_button1() {
	    driver.findElement(By.xpath("/html/body/div[2]/div[3]/div/button")).click();
	}
	

@Then("i should see campusDrive on the screen")
public void i_should_see_campus_drive_on_the_screen() {
	 if(  driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div/div[1]/div/div[1]/span")).getText().equalsIgnoreCase("Campus Drive")) {
		 System.out.println("is displayed");
	 }else {
		 System.out.println("is not displayed");
	 } }
@Then("i click on add candidate button")
public void i_click_on_add_candidate_button() {
driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div/div[1]/div/div[2]/button[1]")).click();
}
@Then("i enter full name as {string}")
public void i_enter_full_name_as(String string) {
	driver.findElement(By.xpath("/html/body/div[2]/div[3]/div/div[2]/input")).sendKeys(string);
}
@Then("i enter email address as {string}")
public void i_enter_email_address_as(String string) {
	driver.findElement(By.xpath("/html/body/div[2]/div[3]/div/div[3]/input")).sendKeys(string);
}
@Then("i enter phone number as {string}")
public void i_enter_phone_number_as(String string) {
	driver.findElement(By.xpath("/html/body/div[2]/div[3]/div/div[4]/input")).sendKeys(string);
}
@Then("i click add candidate buttonn")
public void i_click_add_candidate_buttonn() {
	driver.findElement(By.xpath("/html/body/div[2]/div[3]/div/button")).click();
}
@Then("i should see candidate on display")
public void i_should_see_candidate_on_display() {
	 if(  driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div/div[3]/div[2]/div[2]/span[1]")).getText().equalsIgnoreCase("uday")) {
		 System.out.println("is displayed");
	 }else {
		 System.out.println("is not displayed");
	 } 

}
@Then("i click on send button")
public void i_click_on_send_button() {
driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div/div[3]/div[2]/div[2]/span[4]/button")).click();
}
@Then("i click delete icon")
public void i_click_delete_icon() throws IOException {
	driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div/div[3]/div[2]/div[2]/span[6]/button")).click();
	 TakesScreenshot ts = (TakesScreenshot)driver;
	 	File srcfile = ts.getScreenshotAs(OutputType.FILE);
	 	File trgfile = new File("c:\\temp\\campusdrive\\campusdrive_before_refresh_defect.png");
	 	
	 	FileUtils.copyFile(srcfile, trgfile);
}
@Then("i shoud see  created drive")
public void i_shoud_see_created_drive() throws IOException, InterruptedException {

//	 if(driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[1]/div/div[3]/div")).getText().equalsIgnoreCase("LionIX")){
//		 System.out.println("is displayed");
//	 }else {
//		 System.out.println("is not displayed");
//		 TakesScreenshot ts = (TakesScreenshot)driver;
//	    	File srcfile = ts.getScreenshotAs(OutputType.FILE);
//	    	File trgfile = new File("c:\\temp\\campusDrivenotti_defect.png");
//	    	
//	    	FileUtils.copyFile(srcfile, trgfile);
//		 
//	 } 
	Thread.sleep(2000);
	 TakesScreenshot ts = (TakesScreenshot)driver;
 	File srcfile = ts.getScreenshotAs(OutputType.FILE);
 	File trgfile = new File("c:\\temp\\campusdrive\\\\campusdrive_after_refresh_defect.png");
 	
 	FileUtils.copyFile(srcfile, trgfile);
	
}
@Then("i should see all drives")
public void i_should_see_all_drives() {
 if(driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[1]/div/div[1]/div")).getText().equalsIgnoreCase("Campus Drive")) {
	 System.out.println("is displayed");
 }
 else {
	 System.out.println("is not displayed");	 
 }
}
@Then("i click on delete icon")
public void i_click_on_delete_icon() {
  driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[1]/div/div[1]/div/button")).click();
}
@Then("i can not see deleted drive on screen")
public void i_can_not_see_deleted_drive_on_screen() throws IOException, InterruptedException {
	 if(  driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[1]/div/div[1]/div/div/span")).getText().equalsIgnoreCase("Campus Drive")) {
		 Thread.sleep(2000);
		 System.out.println("is displayed");
		 TakesScreenshot ts = (TakesScreenshot)driver;
	    	File srcfile = ts.getScreenshotAs(OutputType.FILE);
	    	File trgfile = new File("c:\\temp\\campusDrive\\i can not see deleted drive on screen_defect.png");
	    	
	    	FileUtils.copyFile(srcfile, trgfile);
	 }else {
		 System.out.println("is not displayed"); 
	 } 
}
//Employee Module Test cases
@Then("i click on Employees")
public void i_click_on_employees() {
   driver.findElement(By.xpath("/html/body/div[2]/div[46]/div/div[5]")).click();
   }
@Then("it should redirected to Employees page")
public void it_should_redirected_to_employees_page() {
   if(driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[1]/div[1]/h2")).getText().equalsIgnoreCase("Employees")) {
	   System.out.println("is displayed");  }
   else {
	   System.out.println("is not displayed");
   }
   }
   
@Then("i enter employee name in search bar as {string}")
public void i_enter_employee_name_in_search_bar_as(String string) throws InterruptedException {
   driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/div/div/input")).sendKeys(string);
   Thread.sleep(5000);
}
@Then("i should see the employee on the screen")
public void i_should_see_the_employee_on_the_screen() throws IOException, InterruptedException {
	 if(  driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div[3]/table/tbody/tr/td[1]/div")).getText().equalsIgnoreCase("Meera Reddy")) {
		 System.out.println("is displayed");
	 }else {
		 Thread.sleep(2000);
		 System.out.println("is not displayed");
		 TakesScreenshot ts = (TakesScreenshot)driver;
	    	File srcfile = ts.getScreenshotAs(OutputType.FILE);
	    	File trgfile = new File("c:\\temp\\Employess\\i should see the employee on the screen_defect.png");
	    	FileUtils.copyFile(srcfile, trgfile); 
	 } 
}
//// Employee Login Test cases
@Then("i should see Employee module")
public void i_should_see_employee_module() {
	if(driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[1]/div[1]/h2")).getText().equalsIgnoreCase("Employees")) {
		   System.out.println("is displayed");  }
	   else {
		   System.out.println("is not displayed");
	   }
}

}




