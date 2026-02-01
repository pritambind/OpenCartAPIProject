package pojo;

import java.util.List;

public class Cart {

    private int userId;
    private String date;
    private List<ProductItem> products;

    // No-args constructor
    public Cart() {
    }

    // Parameterized constructor
    public Cart(int userId, String date, List<ProductItem> products) {
 
        this.userId = userId;
        this.date = date;
        this.products = products;
    }

    
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public List<ProductItem> getProducts() {
        return products;
    }

    public void setProducts(List<ProductItem> products) {
        this.products = products;
    }
}

