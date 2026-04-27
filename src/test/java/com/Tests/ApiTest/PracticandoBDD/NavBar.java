package com.Tests.ApiTest.PracticandoBDD;

import com.microsoft.playwright.Page;

public class NavBar {
    private Page page;
    private static final String HOME_LINK = "a[href='/']";

    public NavBar(Page page) {
        this.page = page;
    }

    public void openHomePage() {
        page.navigate("https://practicetestautomation.com/practice-test-ecommerce/");
    }
}
