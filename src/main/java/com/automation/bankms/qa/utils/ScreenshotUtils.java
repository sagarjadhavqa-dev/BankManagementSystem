package com.automation.bankms.qa.utils;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import com.automation.bankms.qa.driver.DriverManager;

public class ScreenshotUtils  {
	
	public static String takeScreenshot(String TestName) 
	{
		String path=System.getProperty("user.dir")+"/Screenshots/"+TestName+"_"+System.currentTimeMillis()+".png";
		try {
		File Sourcelocation = ((TakesScreenshot)DriverManager.getDriver()).getScreenshotAs(OutputType.FILE);
		
		File destinationlocation=new File(path);
		
		
			FileHandler.copy(Sourcelocation, destinationlocation);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return path;
	}

}
