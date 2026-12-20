package playwrightsessions;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DemoWebsite {
    public static void main(String args[]){
        Playwright playwright=Playwright.create();
       BrowserType.LaunchOptions lp=new BrowserType.LaunchOptions();
        lp.setChannel("chrome");
        lp.setHeadless(false);
        Browser browser=playwright.chromium().launch(lp);
//        Browser browser=playwright.chromium().launch(); - will open chromium
//        Browser browser=playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page =browser.newPage();
        page.navigate("https://demoqa.com/text-box");
        String title=page.title();
        String name="Jan2sen";
        String email="ansen@trest.com";
       Locator fullName= page.getByPlaceholder("Full Name",new Page.GetByPlaceholderOptions().setExact(true));
       fullName.fill(name);
      Locator userEmail= page.locator("#userEmail");
        userEmail.fill(email);
        Locator submitBtn=page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit"));
      submitBtn.click();
        System.out.println(title);
        System.out.println(page.getByText("Name:"+name).textContent());
        System.out.println(page.getByText("Email:"+email).textContent());

      assertThat(page.getByText("Name:"+name)).isVisible();
      assertThat(page.getByText("Email:"+email)).isVisible();

//        browser.close();
//        playwright.close();
    }
}
