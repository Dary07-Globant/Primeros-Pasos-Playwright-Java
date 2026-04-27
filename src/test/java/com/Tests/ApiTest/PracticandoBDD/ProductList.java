package com.Tests.ApiTest.PracticandoBDD;

import com.microsoft.playwright.Page;
import java.util.List;
import java.util.stream.Collectors;

public class ProductList {
    private Page page;
    private static final String PRODUCT_ITEMS = ".product";
    private static final String PRODUCT_NAME = ".product-name";
    private static final String PRODUCT_PRICE = ".price";
    private static final String COMPLETION_MESSAGE = ".woocommerce-info, .woocommerce-message";

    public ProductList(Page page) {
        this.page = page;
    }

    public List<String> getProductNames() {
        return page.locator(PRODUCT_ITEMS).all().stream()
            .map(product -> product.locator(PRODUCT_NAME).textContent())
            .collect(Collectors.toList());
    }

    public List<ProductSummary> getProductSummaries() {
        return page.locator(PRODUCT_ITEMS).all().stream()
            .map(product -> {
                String name = product.locator(PRODUCT_NAME).textContent();
                String price = product.locator(PRODUCT_PRICE).textContent();
                return new ProductSummary(name, price);
            })
            .collect(Collectors.toList());
    }

    public String getSearchCompletedMessage() {
        return page.locator(COMPLETION_MESSAGE).textContent();
    }
}
