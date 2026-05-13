package org.one;

import org.base.BaseClass;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class HooksClass extends BaseClass{
	@Before
	public void beforeclass() {
		loadDriver();
	}
	@After
	public void afterclass() {
		quit();
	}
}