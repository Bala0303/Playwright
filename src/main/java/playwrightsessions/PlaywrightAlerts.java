package playwrightsessions;

import com.microsoft.playwright.*;

public class PlaywrightAlerts {
    public static void main(String args[]){
        Playwright playwright=Playwright.create();
       Browser browser= playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
       BrowserContext context = browser.newContext();
        Page page=context.newPage();
//        page.navigate("https://demoqa.com/alerts", new Page.NavigateOptions().setTimeout(20000));
        page.navigate("https://demoqa.com/alerts");

        System.out.println("Page loaded");
//        page.click("#alertButton");
        page.locator("#alertButton").click();

        //test
        //testBranch2 and check the pull
        page.onDialog(dialog -> {
            System.out.println(dialog.message());
            dialog.accept();
        });

        //git testBranch1 and Master
//        page.close();
//        browser.close();
//        playwright.close();
    }
}
