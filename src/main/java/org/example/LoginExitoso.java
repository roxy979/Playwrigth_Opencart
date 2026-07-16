package org.example;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class LoginExitoso{
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
          String username = "practica@mail.com";
          String password = "loginexitoso";

            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                    .setHeadless(false));

            BrowserContext context = browser.newContext();
            Page page = context.newPage();

            page.navigate("https://opencart.abstracta.us/");

            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" My Account")).click();
            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Login")).click();
            page.getByPlaceholder("E-Mail Address").click();
            page.getByPlaceholder("E-Mail Address").fill(username);
            page.getByPlaceholder("Password").click();
            page.getByPlaceholder("Password").fill(password);
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
            assertThat(page.locator("//h2[text()='My Account']")).isVisible();
            System.out.println("Login successfull");
        }
    }
}