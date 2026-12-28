package payloads;

import com.github.javafaker.Faker;
import pojo.Product;
import utils.ConfigReader;

import java.util.Random;

public class ProductsRequestPayload {



    private static final Faker faker = new Faker();
       private static final  String categories [] = {"Electronics","Home","Cloths","Mobiles","Laptops"};
       private static final  Random random = new Random();

    public static Product requestPayload() {
        String title = faker.commerce().productName();
        double price = Double.parseDouble(faker.commerce().price());
        String description = faker.lorem().sentence();
        String imageUrl = "https://your-test-image-host/path/test-product.png";
        String category = categories[random.nextInt(categories.length)];

        Product pr = new Product(title,price,description,category,imageUrl);
        return pr;






    }
}
