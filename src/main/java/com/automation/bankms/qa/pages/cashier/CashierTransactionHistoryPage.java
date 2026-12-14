package com.automation.bankms.qa.pages.cashier;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.slf4j.Logger;
import org.testng.asserts.SoftAssert;

import com.automation.bankms.qa.driver.DriverManager;
import com.automation.bankms.qa.utils.LogManagerUtil;
import com.automation.bankms.qa.utils.WaitUtils;

public class CashierTransactionHistoryPage {
	
	//elements
	
	By transactionhistorypagetitle=By.xpath("//h6[text()='Transaction Details']");
	By showentriesdropdown=By.xpath("//select[@name='dataTable_length']");
	By inputsearchbox=By.xpath("//input[@type='search']");
	By srnoheader=By.xpath("//table[@id='dataTable']/thead/tr/th[1]");
	By transactionnumberheader=By.xpath("//table[@id='dataTable']/thead/tr/th[2]");
	By receivedorsentaccountnumberheader=By.xpath("//table[@id='dataTable']/thead/tr/th[3]");
	By amountheader=By.xpath("//table[@id='dataTable']/thead/tr/th[4]");
	By transactiontypeheader=By.xpath("//table[@id='dataTable']/thead/tr/th[5]");
	By statusheader=By.xpath("//table[@id='dataTable']/thead/tr/th[6]");
	By transactiondateheader=By.xpath("//table[@id='dataTable']/thead/tr/th[7]");
	By previousbutton=By.id("dataTable_previous");
	By nextbutton=By.id("dataTable_next");
	By accountholdertext=By.xpath("//h1[contains(text(),'870644954')]");
	By listofheaders=By.xpath("//table[@id='dataTable']/thead/tr/th");
	By transactionhistorytable=By.xpath("//table[@id='dataTable']");
	By rows=By.xpath("//table[@id='dataTable']/tbody/tr");
	By entriestext=By.xpath("//div[@id='dataTable_info']");
	By listoftransactionnumbers=By.xpath("//table[@id='dataTable']/tbody/tr/td[2]");
	By listofamount=By.xpath("//table[@id='dataTable']/tbody/tr/td[4]");
	By listofstatus=By.xpath("//table[@id='dataTable']/tbody/tr/td[6]/span");
	By listofdates=By.xpath("//table[@id='dataTable']/tbody/tr/td[7]");
	By thirdpage=By.xpath("//ul[@class='pagination']/li[4]");
	By secondpage=By.xpath("//ul[@class='pagination']/li[3]");
	By dashboardsidebar=By.xpath("(//a[@href='dashboard.php'])[2]");
	By tablecellvalue=By.xpath("//table[@id='dataTable']/tbody/tr/td");
	By username=By.xpath("//a[@id='userDropdown']/span");
	
	
	public WebDriver driver;
	public WaitUtils wait;
	public SoftAssert soft;
	public Select select;
	protected static final Logger log=LogManagerUtil.getLogger(CashierTransactionHistoryPage.class);
	
	//constructor
	public CashierTransactionHistoryPage()
	{
		log.info("Initializing Driver");
		driver=DriverManager.getDriver();
		wait=new WaitUtils(20000);
		soft=new SoftAssert();
		
		
	}
	//action methods
	public String getTitleofTransactionHistoryPage()
	{
		wait.waitforElementToBeVisible(transactionhistorypagetitle);
		return driver.findElement(transactionhistorypagetitle).getText();
	}
	
	public void enterTransactionDetailsinSearchInputBox(String TransactionDetail)
	{
		wait.waitforElementToBeVisible(inputsearchbox);
		driver.findElement(inputsearchbox).sendKeys(TransactionDetail);
	}
	
	public void selectEntriesFromDropdown(String noofentries)
	{
		wait.waitforElementToBePresent(showentriesdropdown);
		select=new Select(driver.findElement(showentriesdropdown));
		select.selectByValue(noofentries);
	}
	
	public void clickonPreviousButton() 
	{
		do {
			
		wait.waitforElementToBeClickable(previousbutton);
		driver.findElement(previousbutton).click();
		}
		while(goToPrevPage());
	}
	
	public void clickonNextButton() 
	{
		do {
			
		wait.waitforElementToBeClickable(nextbutton);
		driver.findElement(nextbutton).click();
		}while(goToNextPage());
	}
	
	public void clickOnSrNoHeader()
	{
		wait.waitforElementToBeClickable(srnoheader);
		driver.findElement(srnoheader).click();
		
	}
	
	public void clickOnTransactionNumberHeader()
	{
		wait.waitforElementToBeClickable(transactionnumberheader);
		driver.findElement(transactionnumberheader).click();
		
	}
	
	public void clickOnReceivedorSentAccountNumberHeader()
	{
		wait.waitforElementToBeClickable(receivedorsentaccountnumberheader);
		driver.findElement(receivedorsentaccountnumberheader).click();
		
	}
	
	
	public void clickOnAmountHeader()
	{
		wait.waitforElementToBeClickable(amountheader);
		driver.findElement(amountheader).click();
		
	}
	
	public void clickOnTransactionTypeHeader()
	{
		wait.waitforElementToBeClickable(transactiontypeheader);
		driver.findElement(transactiontypeheader).click();
		
	}
	
	public void clickOnStatusHeader()
	{
		wait.waitforElementToBeClickable(statusheader);
		driver.findElement(statusheader).click();
	}
	
	public void clickOnTransactionDateHeader()
	{
		wait.waitforElementToBeClickable(transactiondateheader);
		driver.findElement(transactiondateheader).click();
	}
	
	public String getTextofAccountHolder()
	{
		return driver.findElement(accountholdertext).getText();
	}
	
	
	public void checkPresenceofallHeadersinTransactionHistoryTable()
	{
		wait.waitforElementToBeVisible(transactionhistorytable);
		log.info("Table loaded successfully");
		
		String [] headervalues= {"S.No","Transaction Number","Received/Sent Account No","Amount","Transaction Type","Status","Txn Date"};
		
		ArrayList<String> expectedlist=new ArrayList<String>(Arrays.asList(headervalues));
		
		List<WebElement> extractedlistfromWebPage = driver.findElements(listofheaders);
		
		ArrayList<String> actuallist=new ArrayList<String>();
	
		
		for(WebElement extractedheader:extractedlistfromWebPage)
		{
			String header=extractedheader.getText();
			actuallist.add(header);
		}
		
	   soft.assertEquals(expectedlist, actuallist,"The Headers of the table are not loaded successfully");
		
		
		soft.assertAll();
		
		
		
	}
	
	public int checkDefaultNumberofRowsonSinglePage()
	{
		return driver.findElements(rows).size();
	}
	
	public String checkEntriesText()
	{
		return driver.findElement(entriestext).getText();
	}
	
	public boolean checkValuesPresentinTransactionColumnAfterSearch(String searchedtransactionnumber)
	{
		do {
		
		List<WebElement> listoftransactions = driver.findElements(listoftransactionnumbers);
		for(WebElement transaction:listoftransactions)
		{
			String valueoftransaction = transaction.getText();
			if(!valueoftransaction.equals(searchedtransactionnumber))
			{
				return false;
			}
			
			
		
		}
		
		
		}
		while(goToNextPage());
		return true;
	}
	
	public boolean checkValuesPresentinAmountColumnAfterSearch(String searchedamount)
	{
		do {
		List<WebElement> amountlist = driver.findElements(listofamount);
		for(WebElement amount:amountlist)
		{
			String valueofamount = amount.getText();
			if(!valueofamount.equals(searchedamount))
			{
				return false;
			}
			
			
		
		}
		
		
		}
		while(goToNextPage());
		return true;
	}
	
	public boolean checkValuesPresentinStatusColumnAfterSearch(String searchedstatus)
	{
		do {
		List<WebElement> statuslist = driver.findElements(listofstatus);
		for(WebElement status:statuslist)
		{
			String valueofstatus = status.getText();
			if(!valueofstatus.equals(searchedstatus))
			{
				return false;
			}
			
			
		
		}
		
		
		}while(goToNextPage());
		return true;
	}
	
	public boolean goToNextPage()
	{
		
		String attributevalue = driver.findElement(nextbutton).getAttribute("class");
		while(!attributevalue.contains("disabled"))
		{
			wait.waitforElementToBeVisible(rows);
			driver.findElement(nextbutton).click();
			return true;
		}
		
		return false;
			
	}
	
	public boolean goToPrevPage()
	{
		
		String attributevalue = driver.findElement(previousbutton).getAttribute("class");
		while(!attributevalue.contains("disabled"))
		{
			wait.waitforElementToBeVisible(rows);
			driver.findElement(previousbutton).click();
			return true;
		}
		
		return false;
			
	}
	
	
	public ArrayList<Long> extractListofAmountFromWebPage()
	{
		ArrayList<Long> al=new ArrayList<Long>();
		do {
		List<WebElement> listofamountvalue = driver.findElements(listofamount);
		
		
		
		for(WebElement amount:listofamountvalue)
		{
			al.add(Long.parseLong(amount.getText()));
		}
		
		}
		while(goToNextPage());
		
		return al;
	}
	
	public ArrayList<LocalDateTime> extractListofDateandTimeFromWebPage()
	{
		ArrayList<LocalDateTime> al=new ArrayList<LocalDateTime>();
		do {
		DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		List<WebElement> datelist = driver.findElements(listofdates);
		
		
		for(WebElement date:datelist)
		{
			al.add(LocalDateTime.parse(date.getText(), formatter));
		}
		}
		while(goToNextPage());
		
		return al;
	}
	
	
	public void clickOnThirdPage()
	{
		driver.findElement(thirdpage).click();
	}
	
	public void clickOnSecondPage()
	{
		driver.findElement(secondpage).click();
	}
	
	public void clickOnDashboardSideBarLink()
	{
		driver.findElement(dashboardsidebar).click();
	}
	
	public void navigatingBackToPreviousPage()
	{
		driver.navigate().back();
	}
	
	public String getTransactionTableCellValue()
	{
		return driver.findElement(tablecellvalue).getText();
	}
	
	
	public String getNameofUser()
	{
		return driver.findElement(username).getText();
	}
	
	
	
	
	
	
	
	
	
	

}
