package com.automation.bankms.qa.webtestcases.cashier;

import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.util.ArrayList;

import org.slf4j.Logger;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.automation.bankms.qa.base.TestBase;
import com.automation.bankms.qa.config.ConfigReader;
import com.automation.bankms.qa.driver.DriverManager;
import com.automation.bankms.qa.pages.cashier.CashierDashboardPage;
import com.automation.bankms.qa.pages.cashier.CashierLoginPage;
import com.automation.bankms.qa.pages.cashier.CashierSearchAccountHoldersPage;
import com.automation.bankms.qa.pages.cashier.CashierTransactionHistoryPage;
import com.automation.bankms.qa.pages.user.Homepage;
import com.automation.bankms.qa.utils.LogManagerUtil;
import com.automation.bankms.qa.utils.SortUtils;
import com.automation.bankms.qa.utils.WaitUtils;
import com.automation.bankms.qa.utils.WindowUtils;

public class CashierUserTransactionHistoryTest extends TestBase {
	
	protected static final Logger log=LogManagerUtil.getLogger(CashierUserTransactionHistoryTest.class);
	
	public WaitUtils wait;
	public SoftAssert soft;
	public WindowUtils window;
	public Homepage hp;
	public SortUtils sort;
	public CashierLoginPage clp;
	public CashierDashboardPage cdp;
	public CashierSearchAccountHoldersPage csahp;
	public CashierTransactionHistoryPage cthp;
	
	
	
	
	@BeforeMethod
	public void setup(Method method,ITestContext context)
	{
		log.info("Starting Test ===>" +method.getName());
		
		Initialization();
		log.info("Initializing Wait Utils");
		wait=new WaitUtils(20000);
		log.info("Initializing Soft Asserts");
		soft=new SoftAssert();
		log.info("Initializing Sort Utils");
		sort=new SortUtils();
		log.info("Initializing Window Utils");
		window=new WindowUtils(DriverManager.getDriver());
		
		hp=new Homepage();
		
		hp.checkCashierLinkisClickable();
		log.info("Checked Cashier link is now clickable");
		
		hp.clickoncashierloginlink();
		log.info("Clicked on Cashier Login Link");
		log.info("Navigating to Cashier Login Page");
		clp=new CashierLoginPage();
		log.info("Check Employee Id input field is enabled");
		clp.checkEmployeeIdInputFieldisEnabled();
		log.info("Checked Employee Id input field is now enabled");
		log.info("Check Password input field is enabled");
		clp.checkPasswordInputFieldisEnabled();
		log.info("Checked Password input field is now enabled");
		clp.enterEmployeeId(ConfigReader.getProperty("cashieremployeeid"));
		log.info("Entered Employee id");
		clp.enterPassword(ConfigReader.getProperty("cashierpassword"));
		log.info("Entered Password");
		clp.clickOnLoginbutton();
		log.info("Clicked on Login Button");
		log.info("Navigating to Dashboard Page");
		cdp=new CashierDashboardPage();
		soft.assertEquals(cdp.getNameofUser(),"Vikram Joshi");
		log.info("Validate User consistency on Dashboard Page");
		cdp.clickOnSearchAccountHolderLink();
		log.info("Clicked on Search Account Holder Link");
		log.info("Navigating to Cashier Search Account Holders Page");
		csahp=new CashierSearchAccountHoldersPage();
		soft.assertEquals(csahp.getNameofUser(),"Vikram Joshi");
		log.info("Validate User consistency on Search Account Holders Page");
		csahp.enterNameOrAccountnumberOrMobilenumber("Pooja");
		csahp.checkWorkingofSearchFieldByName("Pooja");
		log.info("Entered Transaction Details");
		csahp.clickOnSearchButton();
		log.info("Clicked on Search Button");
		csahp.checkPresenceofSearchAccountHolderPageTable();
		log.info("Checked table loaded successfully");
		
		
		
		
	}
	
	@Test
	public void TC400_verifyTransactionHistoryPageLoadsWithCorrectAccountDetailsTest()
	{
		
		String accountnumbervalue = csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Clicked on Transaction History Button");
		wait.waitForNewWindowToOpen(0);
		log.info("Navigating to Cashier transaction History Page");
		window.switchToNewWindow();
		cthp=new CashierTransactionHistoryPage();
		String detailofaccountholder = cthp.getTextofAccountHolder();
		soft.assertTrue(detailofaccountholder.contains(accountnumbervalue), "TC400 Failed, The Transaction History Page is not loaded with Correct Account Details");
		soft.assertAll();
		
		
		
		
		
	}
	
	
	@Test
	public void TC401_verifyAllTransactionColumnsAreDisplayedCorrectly()
	{
		
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Clicked on Transaction History Button");
		wait.waitForNewWindowToOpen(0);
		log.info("Navigating to Cashier transaction History Page");
		window.switchToNewWindow();
		cthp=new CashierTransactionHistoryPage();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		
		
		
		
		
	}
	
	@Test
	public void TC402_Verifydefaultentriesshownis10perpage()
	{
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Clicked on Transaction History Button");
		wait.waitForNewWindowToOpen(0);
		log.info("Navigating to Cashier transaction History Page");
		window.switchToNewWindow();
		cthp=new CashierTransactionHistoryPage();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		int defaulttransactionsonsinglepage=cthp.checkDefaultNumberofRowsonSinglePage();
		log.info("Checking the default transaction entries count on single page");
		soft.assertTrue(defaulttransactionsonsinglepage<=10,"TC402 Failed,The Default transaction entries are not 10");
		log.info("Checking the default transaction entries text on first page");
		soft.assertTrue(cthp.checkEntriesText().contains("Showing 1 to 10"), "TC402 Failed,The Default transaction entries text is not shown on first page");
		
		soft.assertAll();
		
	}
	
	@Test
	public void TC403_VerifyChangingEntriesPerPageTo25ShowsAllRemainingRecords()
	{
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Clicked on Transaction History Button");
		wait.waitForNewWindowToOpen(0);
		log.info("Navigating to Cashier transaction History Page");
		window.switchToNewWindow();
		cthp=new CashierTransactionHistoryPage();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		cthp.selectEntriesFromDropdown("25");
		
		int defaulttransactionsonsinglepage=cthp.checkDefaultNumberofRowsonSinglePage();
		log.info("Checking the  transaction entries count on single page");
		soft.assertTrue(defaulttransactionsonsinglepage<=25,"TC403 Failed,The Default transaction entries are more than 25");
		log.info("Checking the default transaction entries text on first page");
		soft.assertTrue(cthp.checkEntriesText().contains("Showing 1 to 22"), "TC403 Failed,The changed transaction entries text is not shown on first page");
		
		soft.assertAll();
		
	}
	
	@Test
	public void TC405_VerifySearchFiltersTableByValidTransactionNumber()
	{
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Clicked on Transaction History Button");
		wait.waitForNewWindowToOpen(0);
		log.info("Navigating to Cashier transaction History Page");
		window.switchToNewWindow();
		cthp=new CashierTransactionHistoryPage();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		cthp.enterTransactionDetailsinSearchInputBox("916703837172905");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		boolean statusofsearch = cthp.checkValuesPresentinTransactionColumnAfterSearch("916703837172905");
		soft.assertTrue(statusofsearch, "TC405 Failed,Search Filter validation failed for valid transaction number");
		soft.assertAll();
	}
	
	@Test
	public void TC406_VerifySearchFiltersTableByAmount()
	{
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Clicked on Transaction History Button");
		wait.waitForNewWindowToOpen(0);
		log.info("Navigating to Cashier transaction History Page");
		window.switchToNewWindow();
		cthp=new CashierTransactionHistoryPage();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		cthp.enterTransactionDetailsinSearchInputBox("80000");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		boolean statusofsearch = cthp.checkValuesPresentinAmountColumnAfterSearch("80000");
		soft.assertTrue(statusofsearch, "TC405 Failed,Search Filter validation failed for searched amount");
		soft.assertAll();
	}
	
	@Test
	public void TC407_VerifySearchFiltersTableByStatus()
	{
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Clicked on Transaction History Button");
		wait.waitForNewWindowToOpen(0);
		log.info("Navigating to Cashier transaction History Page");
		window.switchToNewWindow();
		cthp=new CashierTransactionHistoryPage();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		cthp.enterTransactionDetailsinSearchInputBox("Credit");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		boolean statusofsearch = cthp.checkValuesPresentinStatusColumnAfterSearch("Credit");
		soft.assertTrue(statusofsearch, "TC407 Failed,Search Filter validation failed for searched status");
		soft.assertAll();
	}
	
	@Test
	public void TC408A_verifySortingofAmountInAscendingOrder()
	{
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Clicked on Transaction History Button");
		wait.waitForNewWindowToOpen(0);
		log.info("Navigating to Cashier transaction History Page");
		window.switchToNewWindow();
		cthp=new CashierTransactionHistoryPage();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Clicking on Amount Header");
		cthp.clickOnAmountHeader();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Extracting List of Amount Present on WebPage");
		ArrayList<Long> listofamount = cthp.extractListofAmountFromWebPage();
		log.info("Validating Amount is Sorted in Ascending Order");
		boolean status = sort.ismobilenumbersortedinascendingorder(listofamount);
		soft.assertTrue(status, "TC 408 Failed,Amount is not Sorted in Ascending order");
		soft.assertAll();
		
		
		
	}
	
	@Test
	public void TC408B_verifySortingofAmountInDescendingOrder()
	{
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Clicked on Transaction History Button");
		wait.waitForNewWindowToOpen(0);
		log.info("Navigating to Cashier transaction History Page");
		window.switchToNewWindow();
		cthp=new CashierTransactionHistoryPage();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Clicking on Amount Header");
		cthp.clickOnAmountHeader();
		log.info("Again Clicking on Amount Header");
		cthp.clickOnAmountHeader();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Extracting List of Amount Present on WebPage");
		ArrayList<Long> listofamount = cthp.extractListofAmountFromWebPage();
		log.info("Validating Amount is Sorted in Descending Order");
		boolean status = sort.ismobilenumbersortedindescendingorder(listofamount);
		soft.assertTrue(status, "TC 408 B Failed,Amount is not Sorted in Descending order");
		soft.assertAll();
		
		
		
	}
	
	@Test
	public void TC409A_verifySortingofDateAndTimeInAscendingOrder()
	{
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Clicked on Transaction History Button");
		wait.waitForNewWindowToOpen(0);
		log.info("Navigating to Cashier transaction History Page");
		window.switchToNewWindow();
		cthp=new CashierTransactionHistoryPage();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Clicking on Transaction Date Header");
		cthp.clickOnTransactionDateHeader();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Extracting List of Transaction Dates Present on WebPage");
		ArrayList<LocalDateTime> listoftransactiondates = cthp.extractListofDateandTimeFromWebPage();
		log.info("Validating transaction dates are Sorted in Ascending Order");
		boolean status = sort.isDateSortedinAscendingOrder(listoftransactiondates);
		soft.assertTrue(status, "TC 409A Failed,Transaction Dates are not Sorted in Ascending order");
		soft.assertAll();
		
		
		
	}
	
	
	@Test
	public void TC409B_verifySortingofDateAndTimeInDescendingOrder()
	{
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Clicked on Transaction History Button");
		wait.waitForNewWindowToOpen(0);
		log.info("Navigating to Cashier transaction History Page");
		window.switchToNewWindow();
		cthp=new CashierTransactionHistoryPage();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Clicking on Transaction Date Header");
		cthp.clickOnTransactionDateHeader();
		log.info("Again Clicking on Transaction Date Header");
		cthp.clickOnTransactionDateHeader();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Extracting List of Transaction Dates Present on WebPage");
		ArrayList<LocalDateTime> listoftransactiondates = cthp.extractListofDateandTimeFromWebPage();
		log.info("Validating transaction dates are Sorted in Descending Order");
		boolean status = sort.isDateSortedinDescendingOrder(listoftransactiondates);
		soft.assertTrue(status, "TC 409B Failed,Transaction Dates are not Sorted in Descending order");
		soft.assertAll();
		
		
		
	}
	
	@Test
	public void TC410_verifyPreviousandNextButtonNavigatesPagesCorrectly()
	{
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Clicked on Transaction History Button");
		wait.waitForNewWindowToOpen(0);
		log.info("Navigating to Cashier transaction History Page");
		window.switchToNewWindow();
		cthp=new CashierTransactionHistoryPage();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Navigating to Next Pages");
		cthp.clickonNextButton();
		log.info("Navigating to Previous Pages");
		cthp.clickonPreviousButton();
		
		
		
	}
	
	
	@Test
	public void TC411_verifyDirectNavigationToPage3ViaPageNumber()
	{
		log.info("Capturing Account Number of Approved Account Holder");
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Captured Account Number of Approved Account Holder and Clicked it");
		wait.waitForNewWindowToOpen(0);
		log.info("Waiting for new window to open");
		window.switchToNewWindow();
		log.info("Switched to new Window");
		log.info("Navigating to Cashier Transaction History Page");
		cthp=new CashierTransactionHistoryPage();
		log.info("Checking Presence of all Headers in Transaction History Table");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		cthp.clickOnThirdPage();
		log.info("Clicked on Third Page");
		log.info("Checking Presence of all Headers in Transaction History Table");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Checking Entries Text on 3rd Page");
		String textofentrypage=cthp.checkEntriesText();
		soft.assertEquals(textofentrypage, "Showing 21 to 22 of 22 entries","TC 411 Failed,Unable to Navigate directly to third page ");
		soft.assertAll();
		
	}
	
	@Test
	public void TC413_verifySidebarNavigationlinkWorksFromTransactionHistoryPage()
	{
		log.info("Capturing Account Number of Approved Account Holder");
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Captured Account Number of Approved Account Holder and Clicked it");
		wait.waitForNewWindowToOpen(0);
		log.info("Waiting for new window to open");
		window.switchToNewWindow();
		log.info("Switched to new Window");
		log.info("Navigating to Cashier Transaction History Page");
		cthp=new CashierTransactionHistoryPage();
		log.info("Successfully Navigated to Cashier Transaction History Page");
		log.info("Checking Presence of all Headers in Transaction History Table");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Clicking on Dashboard Link on Side Bar");
		cthp.clickOnDashboardSideBarLink();
		log.info("navigating back to Previous Page");
		cthp.navigatingBackToPreviousPage();
		cthp=new CashierTransactionHistoryPage();
		String textofaccountholder = cthp.getTextofAccountHolder();
		soft.assertTrue(textofaccountholder.contains("870644954"),"TC 413 Failed,User is unable to navigate back to Transaction History Page");
		soft.assertAll();
		
		
	}
	
	@Test
	public void TC414_verifySearchwithNonExistentTransactionNumberShowsNoResults()
	{
		log.info("Capturing Account Number of Approved Account Holder");
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Captured Account Number of Approved Account Holder and Clicked it");
		wait.waitForNewWindowToOpen(0);
		log.info("Waiting for new window to open");
		window.switchToNewWindow();
		log.info("Switched to new Window");
		log.info("Navigating to Cashier Transaction History Page");
		cthp=new CashierTransactionHistoryPage();
		log.info("Successfully Navigated to Cashier Transaction History Page");
		log.info("Checking Presence of all Headers in Transaction History Table");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Entering Transaction Number in Search Box");
		cthp.enterTransactionDetailsinSearchInputBox("XXXXNOTFOUND123");
		log.info("Entered Transaction Number in Search Box");
		log.info("Checking Presence of all Headers in Transaction History Table after input");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		String tablevalue=cthp.getTransactionTableCellValue();
		soft.assertEquals(tablevalue, "No matching records found","TC 414 Failed, No results was not Shown");
		soft.assertAll();
		
		
	}
	
	@Test
	public void TC415_verifySearchBoxHandlesSQLInjectionStringsSafely()
	{
		log.info("Capturing Account Number of Approved Account Holder");
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Captured Account Number of Approved Account Holder and Clicked it");
		wait.waitForNewWindowToOpen(0);
		log.info("Waiting for new window to open");
		window.switchToNewWindow();
		log.info("Switched to new Window");
		log.info("Navigating to Cashier Transaction History Page");
		cthp=new CashierTransactionHistoryPage();
		log.info("Successfully Navigated to Cashier Transaction History Page");
		log.info("Checking Presence of all Headers in Transaction History Table");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Entering SQL Injection Value in Search Box");
		cthp.enterTransactionDetailsinSearchInputBox("OR 1=1 --");
		log.info("Entered SQL Injection Value in Search Box");
		log.info("Checking Presence of all Headers in Transaction History Table after input");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		String tablevalue=cthp.getTransactionTableCellValue();
		soft.assertEquals(tablevalue, "No matching records found","TC 415 Failed, Results from database where shown");
		soft.assertAll();
		
		
	}
	

	@Test
	public void TC419_verifyEnteringOnlySpacesinSearchBoxDoesNotBreakTable()
	{
		log.info("Capturing Account Number of Approved Account Holder");
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Captured Account Number of Approved Account Holder and Clicked it");
		wait.waitForNewWindowToOpen(0);
		log.info("Waiting for new window to open");
		window.switchToNewWindow();
		log.info("Switched to new Window");
		log.info("Navigating to Cashier Transaction History Page");
		cthp=new CashierTransactionHistoryPage();
		log.info("Successfully Navigated to Cashier Transaction History Page");
		log.info("Checking Presence of all Headers in Transaction History Table");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Entering Empty Spaces in Search Box");
		cthp.enterTransactionDetailsinSearchInputBox("   ");
		log.info("Entered Empty Spaces in Search Box");
		log.info("Checking Presence of all Headers in Transaction History Table after input");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		int noofentries=cthp.checkDefaultNumberofRowsonSinglePage();
		soft.assertTrue(noofentries> 1,"TC 419 Failed,Error Records where shown");
		soft.assertAll();
		
		
	}
	
	@Test
	public void TC421_verifyNavigationfromSearchAccountresultsToTransactionHistoryLoadsCorrectAccountText()
	{
		log.info("Capturing Account Number of Approved Account Holder");
		String approvedaccountnumbervalue=csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Captured Account Number of Approved Account Holder and Clicked it");
		wait.waitForNewWindowToOpen(0);
		log.info("Waiting for new window to open");
		window.switchToNewWindow();
		log.info("Switched to new Window");
		log.info("Navigating to Cashier Transaction History Page");
		cthp=new CashierTransactionHistoryPage();
		log.info("Successfully Navigated to Cashier Transaction History Page");
		log.info("Checking Presence of all Headers in Transaction History Table");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		String textofAccountholder = cthp.getTextofAccountHolder();
		soft.assertTrue(textofAccountholder.contains(approvedaccountnumbervalue), "TC 421 Failed, Navigation from search account results to transaction history failed");
		
		soft.assertAll();
		
	}
	
	@Test
	public void TC424_verifyLoggedInCashierSessionPersistCorrectlyWhileNavigationThroughPages()
	{
		log.info("Capturing Account Number of Approved Account Holder");
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Captured Account Number of Approved Account Holder and Clicked it");
		wait.waitForNewWindowToOpen(0);
		log.info("Waiting for new window to open");
		window.switchToNewWindow();
		log.info("Switched to new Window");
		log.info("Navigating to Cashier Transaction History Page");
		cthp=new CashierTransactionHistoryPage();
		log.info("Successfully Navigated to Cashier Transaction History Page");
		soft.assertEquals(cthp.getNameofUser(), "Vikram Joshi","TC 424 Failed, Cashier Session is Nor Persistant while navigating through pages");
		
		soft.assertAll();
		
	}
	
	@Test
	public void TC425_verifyCompleteFlowFromLogintoViewingFilteredorSortedTransactionHistoryandLogout()
	{
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Clicked on Transaction History Button");
		wait.waitForNewWindowToOpen(0);
		log.info("Navigating to Cashier transaction History Page");
		window.switchToNewWindow();
		cthp=new CashierTransactionHistoryPage();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		cthp.enterTransactionDetailsinSearchInputBox("Credit");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		boolean statusofsearch = cthp.checkValuesPresentinStatusColumnAfterSearch("Credit");
		soft.assertTrue(statusofsearch, "TC425 Failed,Search Filter validation failed for searched status");
		
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Clicking on Amount Header");
		cthp.clickOnAmountHeader();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Extracting List of Amount Present on WebPage");
		ArrayList<Long> listofamount = cthp.extractListofAmountFromWebPage();
		log.info("Validating Amount is Sorted in Ascending Order");
		boolean status = sort.ismobilenumbersortedinascendingorder(listofamount);
		soft.assertTrue(status, "TC 425 Failed,Amount is not Sorted in Ascending order");
		
		cthp.clickOnSecondPage();
		log.info("Clicked on Second Page");
		log.info("Checking Presence of all Headers in Transaction History Table");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		cdp=new CashierDashboardPage();
		cdp.clickonUserProfileName();
		log.info("Clicked on User Profile Name");
		cdp.clickOnLogoutLink();
		log.info("Clicked on Log Out Link");
		cdp.clickOnConfirmLogoutLink();
		log.info("Clicked on Confirm Log Out Link");
		clp=new CashierLoginPage();
		log.info("Navigated to Cashier Login Page");
		soft.assertEquals(clp.getTitleofCashierLoginPage(),"e-Banking System | Cashier Login","TC 425 Failed,End To End Test Flow Failed ");
		soft.assertAll();
		
		
		
		
	}
	
	@Test
	public void TC428_verifyTransactionHistoryPageLoadsWithinAcceptableTime()
	{   
		long starttime=System.nanoTime();
		String accountnumbervalue = csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Clicked on Transaction History Button & Captured Approved Account Holder Number");
		wait.waitForNewWindowToOpen(0);
		log.info("Navigating to Cashier transaction History Page");
		window.switchToNewWindow();
		cthp=new CashierTransactionHistoryPage();
		String detailofaccountholder = cthp.getTextofAccountHolder();
		long endTime = System.nanoTime();
		double timetaken = (endTime - starttime)/ 1_000_000_000.0;;
		System.out.println("The time taken is " +timetaken);
		soft.assertTrue(detailofaccountholder.contains(accountnumbervalue), "TC 428 Failed, The Transaction History Page is not loaded with Correct Account Details");
		soft.assertTrue(timetaken<3, "TC 428 Failed, The Transaction History Page is not loaded within Acceptable limits");
		
		soft.assertAll();
		
	}
	
	@Test
	public void TC430_verifySearchandSortOperationsRespondQuicklyOnLargeDataSet()
	{   
		long starttime=System.nanoTime();
		
		csahp.capturingAccountNumberofApprovedAccountHolder();
		log.info("Clicked on Transaction History Button");
		wait.waitForNewWindowToOpen(0);
		log.info("Navigating to Cashier transaction History Page");
		window.switchToNewWindow();
		cthp=new CashierTransactionHistoryPage();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		cthp.enterTransactionDetailsinSearchInputBox("Credit");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		boolean statusofsearch = cthp.checkValuesPresentinStatusColumnAfterSearch("Credit");
		soft.assertTrue(statusofsearch, "TC430 Failed,Search Filter validation failed for searched status");
		
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Clicking on Amount Header");
		cthp.clickOnAmountHeader();
		log.info("Waiting for the Transaction History table to load successfully");
		cthp.checkPresenceofallHeadersinTransactionHistoryTable();
		log.info("Extracting List of Amount Present on WebPage");
		ArrayList<Long> listofamount = cthp.extractListofAmountFromWebPage();
		log.info("Validating Amount is Sorted in Ascending Order");
		boolean status = sort.ismobilenumbersortedinascendingorder(listofamount);
		soft.assertTrue(status, "TC 430 Failed,Amount is not Sorted in Ascending order");
		
		
		long endTime = System.nanoTime();
		double timetaken = (endTime - starttime)/ 1_000_000_000.0;
		System.out.println("The time taken is " +timetaken);
		soft.assertTrue(timetaken<3, "TC 430 Failed, Search and Sort Operations Did not Respond Quickly within acceptable limits on large datasets");
		soft.assertAll();
		
	}
	
	
	
	
	@AfterMethod
	public void teardown(Method method)
	{
		log.info("Browser Closed");
		DriverManager.getDriver().quit();
		DriverManager.unload();
		log.info("Ending Test ==> :"+method.getName());
	}
	
	
	
	
	
	
	
	
	

}

