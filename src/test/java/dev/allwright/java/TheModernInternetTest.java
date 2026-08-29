package dev.allwright.java;

import dev.allwright.client.Allwright;
import dev.allwright.client.Browser;
import dev.allwright.client.Page;
import dev.allwright.client.WaitForSelectorOptions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TheModernInternetTest {
    Browser browser;

    @BeforeEach
    public void before() {
        browser = Allwright.launchBrowser();
    }

    @Test
    public void test1() {

        Page page = browser.page();

        page.goTo("https://themoderninternet.vercel.app");
        page.click("//*[@data-slot='card' and .//*[text()='Form Inputs']]//button");
        page.locator("//h1[text()='Form Inputs']").waitFor(new WaitForSelectorOptions(10000,true));
    }

    @AfterEach
    public void after() {
        if (browser != null)
            browser.close();
    }
}
