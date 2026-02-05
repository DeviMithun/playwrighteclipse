package playwrightjenkins;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Jenkinsintegration {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try(Playwright pw = Playwright.create())

		{

		BrowserType browserType = pw.chromium();

		Browser browser =pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		BrowserContext context=browser.newContext();

		Page page = context.newPage();

		page.navigate("http://www.amazon.in");

		page.waitForTimeout(60000);

		String title = page.title();

		System.out.println("Title is "+ title );

		//page.close();

		//browser.close();

		//pw.close();

		}
	}

}
