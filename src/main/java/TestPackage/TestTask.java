package TestPackage;

import org.testng.annotations.Test;

import BasePackage.Basetask;
import PagePackage.PageTask;

public class TestTask extends Basetask {
	
	@Test
	public void Automation() throws Exception {
		PageTask obj = new PageTask(driver);
		obj.verification_title();
		obj.login("Demouserbot07@gmail.com", "123123");
		obj.verification_currenturl();
		obj.collections_all();
		obj.sort_option("3");
		obj.new_Arrivals();
		obj.closecheckout();
		obj.homepage();
		obj.collection_yearlysample();
		obj.addtocartyearlysample();
		obj.capture_Screenshot_Cart();
		
	}

}
