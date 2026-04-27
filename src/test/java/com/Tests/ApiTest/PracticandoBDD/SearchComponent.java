package com.Tests.ApiTest.PracticandoBDD;

import com.microsoft.playwright.Page;

public class SearchComponent {
    private Page page;
    private static final String SEARCH_INPUT = "input[name='s']";
    private static final String SEARCH_BUTTON = "button[type='submit']";
    private static final String FILTER_SELECT = "select.orderby";
    private static final String SORT_SELECT = "select.orderby";

    public SearchComponent(Page page) {
        this.page = page;
    }

    public void searchBy(String searchTerm) {
        page.fill(SEARCH_INPUT, searchTerm);
        page.click(SEARCH_BUTTON);
    }

    public void filterBy(String filterName) {
        page.selectOption(FILTER_SELECT, filterName);
    }

    public void sortBy(String sortFilter) {
        page.selectOption(SORT_SELECT, sortFilter);
    }
}
