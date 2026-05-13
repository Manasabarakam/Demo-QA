package org.test;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class CucumberReports {

	public static void generateReport(String smoke) {
		
	File f = new File("target/");
	
	Configuration c = new Configuration(f,"Amazon Website!");
	
	c.addClassifications("os","Windows");
	c.addClassifications("browser", "chrome");
	c.addClassifications("version","25H2");
	c.addClassifications("sprint", "1");
	c.addClassifications("test number", "1");
	
	List<String> li = new ArrayList<>();
	li.add(smoke);
	
	
	ReportBuilder r = new ReportBuilder(li,c);
	r.generateReports();
	
	}
}
