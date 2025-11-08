package Scripts;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.Expressvisa.ObjectRepository.HomePage;
import com.crm.Expressvisa.GenericLibrary.BaseClass;
import com.crm.Expressvisa.GenericLibrary.ListenerImplements;
@Listeners(ListenerImplements.class)

public class Random1 extends BaseClass{
	@Test
	public void Check() {
		HomePage  hp=new HomePage(driver);
		
		hp.getOrganizationslink().click();
		
		
		
	}	
	

}
