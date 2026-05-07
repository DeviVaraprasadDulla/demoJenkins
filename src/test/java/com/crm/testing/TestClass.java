package com.crm.testing;

import java.io.IOException;

import org.testng.annotations.Test;

import com.crm.generic.baseClass.BaseClass;
import com.crm.generic.fileUtility.PropertyFileUtility;

public class TestClass  extends BaseClass{
	
	PropertyFileUtility propUtility = new PropertyFileUtility();
	
	@Test
	public void TestCase() throws IOException {
		System.out.println("Test method");
	}

}
