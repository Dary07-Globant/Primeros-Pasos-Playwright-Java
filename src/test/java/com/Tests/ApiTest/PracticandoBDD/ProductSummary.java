package com.Tests.ApiTest.PracticandoBDD;

import java.util.Objects;

public class ProductSummary {
    private String product;
    private String price;

    public ProductSummary(String product, String price) {
        this.product = product;
        this.price = price;
    }

    public String getProduct() {
        return product;
    }

    public String getPrice() {
        return price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProductSummary that = (ProductSummary) o;
        return Objects.equals(product, that.product) &&
                Objects.equals(price, that.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(product, price);
    }

    @Override
    public String toString() {
        return "ProductSummary{" +
                "product='" + product + '\'' +
                ", price='" + price + '\'' +
                '}';
    }
}
