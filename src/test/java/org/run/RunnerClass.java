package org.run;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.test.CucumberReports;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;

@RunWith(Cucumber.class)
@CucumberOptions(features="src\\test\\resources\\Amazon\\Tc_SearchProduct.feature",glue={"org.test","org.one"},
plugin= {"pretty",
"json:target\\MavenReport\\sample.json",
"junit:target\\MavenReport\\sample.xml",
"html:target\\MavenReport\\index.html"		
}
//monochrome = true,
//dryRun = true,
//publish = true,
//snippets = SnippetType.CAMELCASE
//tags = "@smoke"

)

public class RunnerClass {

	@AfterClass
	public static void viewReport() {
		CucumberReports.generateReport("target/MavenReport/sample.json");
	}
}
