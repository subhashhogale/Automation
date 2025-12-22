package TestCase;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;
import org.testng.annotations.Test;

import Pom.Loginpage;
import Utility.browseropen;


public class login  extends browseropen  {
	
	
	@Test
	public void singup() throws IOException, InterruptedException, AWTException {
		
		Loginpage lp = new Loginpage(driver);
		lp.loginClick();
		
		String userid = config.getProperty("userid");
		String password = config.getProperty("password");
		
		
		
		
		lp.sendUserName(userid);
		lp.sendPassWord(password);
		
		lp. loginSubmit();
		Thread.sleep(3000);
		lp.loginProfile();
		Thread.sleep(3000);
		lp.loginViewUpdateProfile();
		Thread.sleep(3000);
		lp.clickupdateResume();
		
		
		Thread.sleep(3000);
		
		
		String filePath = "C:\\Users\\subhash\\OneDrive\\Desktop\\NewResume\\my Resume\\New folder\\Resume2.docx";

		// Copy file path to clipboard
		StringSelection ss = new StringSelection(filePath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);

		// Robot class for keyboard operations
		Robot rb = new Robot();

		rb.delay(1000);

		// Press CTRL + V
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_CONTROL);

		// Press ENTER
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);
		
		  String text = "We use cookies to help this site function, understand service usage, and support marketing efforts";

	        // CALLING the static method from TestString class
	        String result = TestString.removeThenAdd(text, "efforts");
	        System.out.println(result);
		 System.out.println("subhash hogale dnyanoba1");
	}
	
	
	

}
