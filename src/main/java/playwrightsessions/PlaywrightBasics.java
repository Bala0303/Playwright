package playwrightsessions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightBasics {
    public static void main(String args[]){
        Playwright playwright=Playwright.create();
       BrowserType.LaunchOptions lp=new BrowserType.LaunchOptions();
        lp.setChannel("chrome");
        lp.setHeadless(false);
        Browser browser=playwright.chromium().launch(lp);
//        Browser browser=playwright.chromium().launch(); - will open chromium
//        Browser browser=playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page =browser.newPage();
        page.navigate("https://www.google.com");
        String title=page.title();
        System.out.println(title);
//        browser.close();
//        playwright.close();
    }
}
