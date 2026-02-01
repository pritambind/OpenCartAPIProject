package pojo;

public class ProductItem {

	    private int productId;
	    private int quantity;

	    // No-args constructor
	    public ProductItem() {
	    }

	    // Parameterized constructor
	    public ProductItem(int productId, int quantity) {
	        this.productId = productId;
	        this.quantity = quantity;
	    }

	    // Getters and Setters
	    public int getProductId() {
	        return productId;
	    }

	    public void setProductId(int productId) {
	        this.productId = productId;
	    }

	    public int getQuantity() {
	        return quantity;
	    }

	    public void setQuantity(int quantity) {
	        this.quantity = quantity;
	    }
	


}
