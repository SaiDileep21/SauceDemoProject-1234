package com.testNG;

import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTest {
	@Test(dataProvider="getData")
	public void addEmployee(String firstname,String lastname) {
		Reporter.log("employee is added "+" "+firstname+" "+lastname,true);
	}
	@DataProvider
	public Object[][] getData() {
		Object [][] objarr=new Object[4][2];
		objarr[0][0]="nagaraju";
		objarr[0][1]="s";
		objarr[1][0]="Nithish";
		objarr[1][1]="s";
		objarr[2][0]="dhanya";
		objarr[2][1]="shree";
		objarr[3][0]="sheha";
		objarr[3][1]="N";
		return objarr;
		
	}

}
