package testcases;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import routes.Routes;

import java.util.Arrays;

import static io.restassured.RestAssured.given;


public class ProductTests extends BaseClass {
    private String[] actualCategories;


    //1) Test to Retrive all products
    @Test
    public void testGetAllProducts() {
        given().
                when().get(Routes.GET_ALLPRODUCTS)
                .then().statusCode(200);
    }

    //2) Test get product by Specific ID

    @Test
    public void testGetProductBYId() {

        int productId = configReader.getIntProperty("productID");
        given().pathParam("id", productId)
                .when().get(Routes.GET_PRODUCT_BY_ID)
                .then().statusCode(200);

    }

    // 3) Get products with limit
    // public static final String GET_PRODUCTS_WITH_LIMIT = "/products?limit={limit}"
    @Test
    public void testGetProductsWithLimit() {
        int limit = configReader.getIntProperty("limit");
        given()

                .queryParam("limit", limit)
                .when()
                .get(Routes.GET_PRODUCTS_WITH_LIMIT)
                .then()
                .statusCode(200);
    }

    //public static final String GET_PRODUCTS_BY_SORR ="/product?sort={order}";
    @Test
    public void testGetPRODUCTSBYSORT() {
        String sort = configReader.getProperty("sort");
        given().queryParam("sort", sort)
                .when().get(Routes.GET_PRODUCTS_BY_SORT)
                .then().statusCode(200);


    }

    //public static final String GET_ALL_CATEGORY= "/products/categories";
    @Test
    public void testGetAllCAtegories() {
        actualCategories = given()
                .when()
                .get(Routes.GET_ALL_CATEGORY)
                .then()
                .statusCode(200)
                .extract()
                .as(String[].class);

        System.out.println(Arrays.toString(actualCategories));

    }

    //public static final String  GET_PRODUCTS_BY_CATEGORY= "/products/category/{category}";
    @Test(dependsOnMethods = {"testGetAllCAtegories"})
    public void testGetPRODUCTBYCATEGORY() {

        try {
            for (String category : actualCategories) {
                Response ProductslistByCategory = given().log().all().pathParam("category", category).
                        when().get(Routes.GET_PRODUCTS_BY_CATEGORY)
                        .then().statusCode(200).extract().response();
                System.out.println(ProductslistByCategory);
            }
            } catch(Exception e){
                throw new RuntimeException("Category field is null", e);
            }
        }
    }
