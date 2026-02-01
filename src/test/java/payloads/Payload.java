package payloads;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import com.github.javafaker.DateAndTime;
import com.github.javafaker.Faker;
import com.github.javafaker.Number;
import com.github.javafaker.IdNumber;

import pojo.Cart;
import pojo.Product;
import pojo.ProductItem;
import utils.ConfigReader;
public class Payload {
	
	 static ConfigReader configreader = new ConfigReader();
	
	public static final Faker faker = new Faker();
	public static final String categories[]= {"electronics","furniture","clothing","groceries","books"};
	
	private static final Random random=new Random();
	
	public static Product productPayload() {
		String title = faker.commerce().productName();
		double price= Double.parseDouble(faker.commerce().price());
		String description = faker.lorem().sentence();
		String category = categories[random.nextInt(categories.length)];
		String imageUrl="https://i.pravatar.cc/100";
		
		Product prodPayload = new Product(title,price,description,category,imageUrl);
		
		return prodPayload;
	}
	
	public static Cart cartPayload(int userid ) {
		
		List<ProductItem> products = new ArrayList<>();
		Date date = faker.date().past(10, TimeUnit.DAYS);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		String dateString = sdf.format(date);
		int productId = faker.number().numberBetween(1, 100);
		int quantity = faker.number().numberBetween(1, 10);
		
		ProductItem proditems = new ProductItem(productId,quantity);
		products.add(proditems);
		
		
		return new Cart(userid,dateString,products);
	}

}
