package com.testNG;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class ConfigAnnotations {
	@BeforeSuite
	public void configBS() {
		Reporter.log("execute before suite",true);
	}
	@BeforeClass
	public void configBC() {
		Reporter.log("execute Before Class",true);
	}
	@BeforeMethod
	public void cofigBM() {
		Reporter.log("execute Before Method",true);
	}

	@AfterMethod
	public void configAM() {
		Reporter.log("execute after Method",true);
	}
	@AfterClass
	public void configAC() {
		Reporter.log("execute After class",true);
	}
	@AfterSuite
	public void configAS() {
		Reporter.log("execute after suite",true);
	}
}
