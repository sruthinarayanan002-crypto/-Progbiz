package progbzapp;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EnquiryPage {
	WebDriver driver;
	
	public EnquiryPage(WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	public void crm()
	{
		Actions act=new Actions(driver);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement crm=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"nav-crm\"]")));
		act.moveToElement(crm).perform();
		crm.click();
		
		WebElement enquir=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"nav-crm-create-enquiry\"]")));
		act.moveToElement(enquir).perform();
		enquir.click();
	}
	

	public void phone()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement country=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer-country-code")));
		Select cn=new Select(country);
		cn.selectByVisibleText("IND +91");
		WebElement phone=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer-phone")));
		phone.sendKeys("9843126534");
	
	}
	public void customer()
	{
	driver.findElement(By.id("TxtCustomer")).sendKeys("Amrutha");
	}
	public void assignto()
	{
		Select assign=new Select(driver.findElement(By.id("assignto")));
		assign.selectByVisibleText("Ashique");
		
	}
	public void followupdate()
	{
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement date=wait.until(ExpectedConditions.elementToBeClickable(By.id("next-followup-date")));
		date.clear();
		date.sendKeys("28-02-2026");
		date.sendKeys(Keys.TAB); 
		date.sendKeys("22:05");
	
	}
	public void followupstatus()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement status=wait.until(ExpectedConditions.elementToBeClickable(By.id("followup")));
		Select followup=new Select(status);
	     followup.selectByVisibleText("Interested");
	 	driver.findElement(By.id("followup-remark")).sendKeys("abcdef");
	}
	public void buisnessvalue()
	{
		driver.findElement(By.id("business-value")).sendKeys("11");
	}
	public void leadquality()
	{
		Select leadquality=new Select(driver.findElement(By.id("lead-quality")));
		leadquality.selectByVisibleText("Warm");
	}
	public void leadsource()
	{
		Select leadsource=new Select(driver.findElement(By.id("leadsource")));
		leadsource.selectByVisibleText("Instagram");
	}
	public void leadsource2()
	{
		Select leadsource=new Select(driver.findElement(By.id("leadsource")));
		leadsource.selectByVisibleText("--Create New--");
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement name=wait.until(ExpectedConditions.elementToBeClickable(By.id("lead-source-name")));
		name.sendKeys("Twitter");
		WebElement save=wait.until(ExpectedConditions.elementToBeClickable(By.id("lead-source-name")));
		save.click();
		driver.findElement(By.id("btn-lead-source-close")).click();
	}
	public void buissnesstype()
	{
	
		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div/div[2]/div/form/div/div[2]/div[6]/div[3]/div[1]/div[2]/input")).click();
		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div/div[2]/div/form/div/div[2]/div[6]/div[3]/div[1]/div[2]/div/div[1]/input")).sendKeys("digital");
		driver.findElement(By.id("multiselect-switch-107")).click();
		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div/div[2]/div/form/div/div[2]/div[6]/div[3]/div[1]/div[2]/div/input")).click();
		
	}
	public void category()
	{	
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement category=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"app\"]/div[1]/div/div/div[2]/div/form/div/div[2]/div[6]/div[3]/div[2]/select")));
		Select cate=new Select(category);
		cate.selectByVisibleText("Digital Marketing");
	
	}
	public void freelance()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement radiobutton1=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"app\"]/div[1]/div/div/div[2]/div/form/div/div[2]/div[6]/div[3]/div[3]/div[2]/input")));
		 radiobutton1.click();
	}
	public void workfromhome()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement radiobutton2=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"app\"]/div[1]/div/div/div[2]/div/form/div/div[2]/div[6]/div[3]/div[3]/div[3]/input")));
		 radiobutton2.click();
	}
	public void workfromoffice()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement radiobutton3=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"app\"]/div[1]/div/div/div[2]/div/form/div/div[2]/div[6]/div[3]/div[3]/div[4]/input")));
		 radiobutton3.click();
	}
	
	public void search()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement search=wait.until(ExpectedConditions.elementToBeClickable(By.id("item-search-input")));
		search.sendKeys("Samsung S24");
	    search.sendKeys(Keys.ENTER);
		WebElement searchin=wait.until(ExpectedConditions.elementToBeClickable(By.id("popup-item-row-0")));
	   searchin.click();
	}
	
	
	public void quantity()
	{
		 WebElement quantity=  driver.findElement(By.id("new-item-quantity"));
		  quantity.sendKeys("2");
		  quantity.clear();
		    quantity.sendKeys(Keys.ARROW_UP);  
		    quantity.sendKeys(Keys.ARROW_UP); 
		   quantity.sendKeys(Keys.ARROW_DOWN); 
	}
	public void add()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		 WebElement add=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("btn-add-item")));
		    add.click();
//		    WebElement edit=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("btn-edit-item-0")));
//		    edit.click();
//		    WebElement description=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("item-description-0")));
//		    description.sendKeys("sdfsdfvfd");
//		    WebElement tick=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"btn-save-item-0\"]/i")));
//		    tick.click();
//		    WebElement delete =wait.until(ExpectedConditions.elementToBeClickable(By.id("btn-delete-item-0")));
//		    delete.click();
		  
	}
	public void addnote() throws InterruptedException
	{
		Actions act=new Actions(driver);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement addnote=wait.until(ExpectedConditions.elementToBeClickable(By.id("btn-toggle-add-note")));
		act.moveToElement(addnote).perform();
		addnote.click();
		driver.findElement(By.id("new-item-description")).sendKeys("nice description");
	}
	public void remarks()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		 WebElement remarks=wait.until(ExpectedConditions.elementToBeClickable(By.id("enquiry-description")));
		    remarks.sendKeys("wesdtfguh");
	}
	public void save()
	{
		Actions act=new Actions(driver);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		 WebElement save=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("btn-save-enquiry")));
		act.moveToElement(save).perform();
		  save.click();
	}
	public void capturename()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		 WebElement enqno=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"app\"]/div[1]/div/div/div[2]/div/div/div[1]/div[1]/div/div/span")));
		 String name=enqno.getText();
		 System.out.println("Enquiry number is " +name);
	}
	public void enquirylisting()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		 WebElement customername=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"basic-info\"]/div[1]/div/div[2]/p[2]")));
		 String cname=customername.getText();
		 System.out.println("customer name is " +cname);
		 
		
		 WebElement assignee=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"basic-info\"]/div[1]/div/div[2]/p[4]")));
		 String asig=assignee.getText();
		 System.out.println(asig);
		
		 
			
		 WebElement status=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"basic-info\"]/div[1]/div/div[1]/p[3]")));
		 String stat=status.getText();
		 System.out.println(stat);
		 
		
	}

}
