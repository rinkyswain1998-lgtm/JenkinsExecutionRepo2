package Demo_Jenkins;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo_JenkinsTest1 {
	
	@Test
public void DemoJenkins() {
		
		Reporter.log(">>>>>>>>*****Hi from Jenkins******<<<<<<<",true);
		Reporter.log(">>>>>>>>*****Hi from Jenkins 2.0******<<<<<<<",true);
	}

}


