package routes;

public class Routes {
	
	public final static String base_url="https://fakestoreapi.com";
	
	//Product
	public static final String GET_ALL_PRODUCTS="/products";
    public static final String GET_PRODUCT_BY_ID = "/products/{id}";
    public static final String GET_PRODUCTS_WITH_LIMIT = "/products?limit={limit}";
    public static final String GET_PRODUCTS_SORTED = "/products?sort={order}";
    public static final String GET_ALL_CATEGORIES = "/products/categories";
    public static final String GET_PRODUCTS_BY_CATEGORY = "/products/category/{category}";
    public static final String CREATE_PRODUCT = "/products";
    public static final String UPDATE_PRODUCT = "/products/{id}";
    public static final String DELETE_PRODUCT = "/products/{id}";
    
    
    //Cart

    // GET APIs
    public static final String GET_ALL_CARTS = "/carts";
    public static final String GET_CART_BY_ID = "/carts/{id}";
    public static final String GET_CARTS_WITH_LIMIT = "/carts?limit={limit}";
    public static final String GET_CARTS_SORTED = "/carts?sort={order}";
    public static final String GET_CARTS_BY_DATE_RANGE =
            "/carts?startDate={startDate}&endDate={endDate}";
    public static final String GET_CARTS_BY_USER_ID = "/carts/user/{userId}";

    // POST API
    public static final String CREATE_CART = "/carts";

    // PUT & PATCH APIs
    public static final String UPDATE_CART = "/carts/{id}";
    public static final String PARTIAL_UPDATE_CART = "/carts/{id}";

    // DELETE API
    public static final String DELETE_CART = "/carts/{id}";
    
    
    //Users
    
    public static final String LOGIN_USER = "/auth/login";

    // GET APIs
    public static final String GET_ALL_USERS = "/users";
    public static final String GET_USER_BY_ID = "/users/{id}";

    // POST APIs
    public static final String CREATE_USER = "/users";

    // PUT & PATCH APIs
    public static final String UPDATE_USER = "/users/{id}";
    public static final String PARTIAL_UPDATE_USER = "/users/{id}";
    
    
   
    

}
