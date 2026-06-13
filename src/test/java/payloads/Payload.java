package payloads;


import com.github.javafaker.Faker;
import pojo.*;

import java.text.SimpleDateFormat;
import java.util.*;

public class Payload {

    private static final Faker faker = new Faker();
    private static final String categories[] = {"electronics", "clothing", "books", "branding", "beauty"};
    private static final Random random = new Random();

    /**
     * Products Payload
     */

    public static Product productPayload() {
        String name = faker.commerce().productName();
        double price = Double.parseDouble(faker.commerce().price());
        String description = faker.lorem().sentence();
        String imageUrl = "https://i.pravatar.cc/100";
        String category = categories[random.nextInt(categories.length)];

        return new Product(name, price, description, imageUrl, category);
    }

    /**
     *Users Payload
     */

    public static User userPayload() {

        String firstname =faker.name().firstName();
        String lastname = faker.name().lastName();
        Name name = new Name(firstname,lastname);

        String lat=faker.address().latitude();
        String lang=faker.address().longitude();
        GeoLocation geoLocation = new GeoLocation(lat,lang);

        String city = faker.address().city();
        String street = faker.address().streetName();
        int number = random.nextInt(10);
        String zipcode=faker.address().zipCode();
        Address address = new Address(city,street,number,zipcode,geoLocation);

        String email = faker.internet().emailAddress();
        String username= faker.name().username();
        String password = faker.internet().password();
        String phoneNumber = faker.phoneNumber().cellPhone();

        User user = new User(email,username,password,name,address,phoneNumber);
        return user;
    }

    /**
     * Cart Payload
     */

    public static Cart cartPayload(int userId) {
        List<CartProduct> products = new ArrayList<>();

        int productId = random.nextInt(100);
        int quantity=random.nextInt(10)+1;

        CartProduct cartProduct = new CartProduct(productId,quantity);
        products.add(cartProduct);
        SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
        String date = outputFormat.format(new Date());

        return new Cart(userId,date,products);
    }

    /**
     * Login Payload
     */

    public static Login loginPayload() {
        String username=faker.name().username();
        String password=faker.internet().password();

        Login login = new Login(username,password);
        return login;

    }


}