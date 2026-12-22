package com.testNG;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class HardAssert {
	@Test
	public void demo() {
		Reporter.log("step1",true);
		Reporter.log("step2",true);
		Assert.assertEquals("hello","hi");
		Reporter.log("step3",true);
		Reporter.log("step4",true);
		
	}

}
