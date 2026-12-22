package com.testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class AddEmployeeTest {
	@Test(invocationCount=10)
	public void addEmployee() {
		Reporter.log("Employee is added --->harry",true);
	}

}
