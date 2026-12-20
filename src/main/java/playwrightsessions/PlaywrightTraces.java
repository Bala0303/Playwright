package playwrightsessions;

import com.microsoft.playwright.*;

import java.nio.file.Paths;

public class PlaywrightTraces {
    public static void main(String args[]){
        Playwright playwright=Playwright.create();
        BrowserType.LaunchOptions lp=new BrowserType.LaunchOptions();
        lp.setChannel("chrome");
        lp.setHeadless(false);
        Browser browser=playwright.chromium().launch(lp);
        BrowserContext context=browser.newContext();

        // Start tracing before creating / navigating a page.
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));
        /// ////////////////
          Page page =context.newPage();
        page.navigate("https://www.google.com");
        String title=page.title();
        System.out.println(title);
//        browser.close();
//        playwright.close();
        // Stop tracing and export it into a zip archive.
        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("trace.zip"))); //End of Tracing//

          page.locator("");
    }
}
