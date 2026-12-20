package playwrightsessions;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;

public class PlaywrightFrames {
    public static void main(String args[]){
        Playwright playwright=Playwright.create();
      Browser browser= playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
     BrowserContext context= browser.newContext();
     Page page =context.newPage();
    page.navigate("https://demoqa.com/frames", new Page.NavigateOptions().setTimeout(60000));
//    page.waitForLoadState(LoadState.DOMCONTENTLOADED);
    FrameLocator frameLocator= page.frameLocator("#frame1");
   Locator locatorText= frameLocator.locator("#sampleHeading");
        System.out.println(locatorText.textContent());

    page.close();
    context.close();
    playwright.close();
    }}
