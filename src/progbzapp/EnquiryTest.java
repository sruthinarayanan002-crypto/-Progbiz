package progbzapp;

import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class EnquiryTest {
	WebDriver driver;
	@Test(enabled=false)
	  public void f1_login_without_companycode()
	  {
		  Loginpage log =new Loginpage(driver);
		log.username();
		log.password();
		log.login();
		log.companycode_errmsg();
		String msgText=log.companycode_errmsg();
		Assert.assertEquals(msgText, "Enter Company Code");
	   
	  }
	@Test(enabled=false)
	public void f2_login_fails()
	{
		Loginpage log =new Loginpage(driver);
		log.companycode();
		log.uname_error();
		log.password_error();
		log.login();
		String errorText=log.loginerrormsg();
		Assert.assertEquals(errorText, "Invalid User Name");
	}
	
  @Test
  public void f3_login_with_valid_credential() throws InterruptedException {

		Thread.sleep(1000);
		Loginpage log =new Loginpage(driver);
		log.companycode();
		log.username();
		log.password();
		log.getPageurl();
		log.login();
		 String actualurl = log.getPageurl();
		 String expectedurl ="https://erptest.prog-biz.com/login" ;
	        Assert.assertEquals(actualurl, expectedurl);   
  }
  @Test
  public void f4_dash_visible() throws InterruptedException
  {
	  Thread.sleep(1000);
	  	String actualUrl = driver.getCurrentUrl();
	    System.out.println("Current URL: " + actualUrl);
	    Assert.assertTrue(actualUrl.contains("/home"), "User is not on the dashboard URL!");
	    System.out.println("Login successful and user is on Dashboard");
  }
   
  @Test
  public void f5_dashboard() throws InterruptedException {
	
	  Thread.sleep(1000);
	  EnquiryPage enq=new EnquiryPage(driver);
	  enq.crm();
	  enq.phone();
	  enq.customer();
	  enq.assignto();
	  enq.followupdate();
	  enq.followupstatus();
	  enq.buisnessvalue();
	  enq.leadquality();
	   enq.leadsource();
	//   enq.leadsource2();
	   enq.buissnesstype();
	  enq.category();
	  enq.freelance();
	  enq.workfromhome();
	 enq.workfromoffice();
	 enq.search();
	 enq.quantity();
	  enq.add();
	 enq.addnote(); 
	 enq.remarks();
	 enq.save();
	  enq.capturename();
	  enq.enquirylisting();
  }
  
  @BeforeClass
  public void beforeClass() {
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--disable-notifications--");
		options.addArguments("--incognito");
		driver = new ChromeDriver(options);
		 driver.get("https://erptest.prog-biz.com/login");
		driver.manage().window().maximize();
  }
  @AfterClass
  public void afterClass() {
	  
	 driver.quit();
  }

}
