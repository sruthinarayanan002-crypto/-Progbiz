package progbzapp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpage {
	WebDriver driver;
	public Loginpage(WebDriver driver)
	{
		this.driver=driver;
	}

	public void companycode()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement companycode=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("companycode")));
		companycode.sendKeys("erptest");
	}
	public void username()
	{
	driver.findElement(By.id("signin-username")).sendKeys("John Doe");
	}
	public void password()
	{
		driver.findElement(By.id("signin-password")).sendKeys("123");
	}
	public void login()
	{
	driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/form/div/div/div/div/div[2]/div[4]/button")).click();
	}
	 public String getPageurl() {
	        return driver.getCurrentUrl();
	     
	  }
	 public String companycode_errmsg()
	 {
		 WebElement errorMsg = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/form/div/div/div/div/div[2]/ul/li"));
		 return errorMsg.getText();
	 }
	 public void uname_error()
	 {
		 driver.findElement(By.id("signin-username")).sendKeys("ttttt");
	 }
	 public void password_error()
	 {
		 driver.findElement(By.id("signin-password")).sendKeys("576");
	 }
	
	public String loginerrormsg()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement loginError=wait.until(ExpectedConditions.elementToBeClickable(By.id("swal2-content")));
		return  loginError.getText();
		
	}
	    

}
