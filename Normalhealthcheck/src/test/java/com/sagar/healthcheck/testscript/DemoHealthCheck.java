package com.sagar.healthcheck.testscript;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DemoHealthCheck {
	@Test
	public void addPatient() {
		Reporter.log("pass as a checkup",true);
	}

}
