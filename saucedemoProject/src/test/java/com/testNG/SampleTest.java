package com.testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SampleTest {
	@Test
	public void createProfile() {
		Reporter.log("dhanya shree profile got rejected today",true);
	}
	@Test(dependsOnMethods="createProfile")
	public void addProfile() {
		Reporter.log("i should add dhanya shree to the next interview",true);
	}

}
