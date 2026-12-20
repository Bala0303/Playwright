package playwrightsessions;

import com.microsoft.playwright.*;

import java.sql.SQLOutput;

public class PlaywrightWindowHandles {

    public static void main(String args[]) throws InterruptedException {

        Playwright playwright = Playwright.create();

        BrowserType.LaunchOptions lp = new BrowserType.LaunchOptions();
        lp.setChannel("chrome");
        lp.setHeadless(false);

        Browser browser = playwright.chromium().launch(lp);
        BrowserContext context = browser.newContext();
        Page page = context.newPage();

//        page.navigate("https://www.google.com");
//
//        System.out.println("Original URL: " + page.url());
//
////        System.out.println("Element count: " +
////                page.locator("a[href='/windows/new']").count());
//
//        Page popup = page.waitForPopup(() -> {
//            page.click("a[href='/windows/new']");
//        });
//
//        System.out.println("Popup URL: " + popup.url());

//
////        popup.close();
//
//        System.out.println("Back to original: " + page.url());
//
////        browser.close();
////        playwright.close();


        page.navigate("https://demoqa.com/browser-windows");

        System.out.println("Popup Title: " + page.title());
        Page popup=page.waitForPopup(() -> {
            page.getByText("New Window",new Page.GetByTextOptions().setExact(true)).click();
        });
        popup.bringToFront();
        popup.waitForLoadState();
        System.out.println("Title: " + popup.title());
        System.out.println(context.pages().size());
        page.bringToFront();
        System.out.println("Title: " + page.title());
        popup.bringToFront();
        popup.close();


    }
}