package org.example;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class SeleccionProd {
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            String username = "practica@mail.com";
            String password = "loginexitoso";

            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                    .setHeadless(false).setSlowMo(900));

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


            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Cameras")).click();
            //System.out.println(page.url());
            assertThat(page.locator(".product-thumb h4 a").first()).isVisible();
            //verificacion producto agregado
            String firstProduct = page.locator(".product-thumb h4 a").nth(0).textContent();

            page.locator(".product-thumb h4 a").first().click();

            page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("* Select")).selectOption("16");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add to Cart")).click();

            assertThat(page.getByText("Success: You have added Canon EOS 5D to your shopping cart!×"))
                    .isVisible();
            System.out.println("Seleccionamos la camara!!");
            //page.getByText("Success: You have added Canon EOS 5D to your shopping cart!×").click();
           /* page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" 1 item(s) - $80.00")).click();
            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" View Cart")).click();
            page.getByRole(AriaRole.CELL, new Page.GetByRoleOptions().setName("Canon EOS 5D Select: Blue Reward Points: 200")).getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Canon EOS 5D")).click();*/
            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" My Account")).click();
            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Logout")).click();
            assertThat(page).hasURL("https://opencart.abstracta.us/index.php?route=account/logout");

            //page.getByText("You have been logged off your account. It is now safe to leave the computer.").click();
            assertThat(page.getByText("You have been logged off your account. It is now safe to leave the computer."))
                    .isVisible();

            System.out.println("Logout succesfull!!!");
        }
    }
}
