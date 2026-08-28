package dev.allwright.java;

import dev.allwright.client.Allwright;
import dev.allwright.client.Browser;
import dev.allwright.client.Page;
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

        page.goTo("https://example.com");

        String title = page.locator("h1").textContent().text();
        System.out.println(title);

        page.locator("xpath=//h1").highlight();
        page.close();
    }

    @AfterEach
    public void after() {
        if (browser != null)
            browser.close();
    }
}
