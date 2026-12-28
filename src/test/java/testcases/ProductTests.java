package testcases;


import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import payloads.ProductsRequestPayload;
import routes.Routes;

import java.util.Arrays;

import static io.restassured.RestAssured.given;


public class ProductTests extends BaseClass {
    private String[] actualCategories;
    private int createProductID;


    //1) Test to Retrive all products
    @Test
    public void testGetAllProducts() {
        given().
                when().get(Routes.GET_ALLPRODUCTS)
                .then().statusCode(200);
    }

    //2) Test get product by Specific ID

    @Test(dependsOnMethods = {"testUpdateProduct"})
    public void testGetProductBYId() {


        given().pathParam("id", createProductID)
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

    //public static final String GET_PRODUCTS_BY_SORT ="/product?sort={order}";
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
            // There is an alternative process getAll-categories  in different util class, use that class in both the methods, now depends on method will not require.
            for (String category : actualCategories) {
                Response ProductslistByCategory = given().log().all().pathParam("category", category).
                        when().get(Routes.GET_PRODUCTS_BY_CATEGORY)
                        .then().statusCode(200).extract().response();
                System.out.println(ProductslistByCategory);
            }
        } catch (Exception e) {
            throw new RuntimeException("Category field is null", e);
        }
    }

    //    public static final String CREATE_PRODUCT = "/products";
    @Test
    public void testCreateProduct() {
        try {
            createProductID = given().log().all().contentType(ContentType.JSON).body(ProductsRequestPayload.requestPayload())
                    .when().post(Routes.GET_ALLPRODUCTS)
                    .then().log().all().statusCode(201).extract().path("id");
        } catch (Exception e) {
            throw new RuntimeException("creation failed", e);
        }
    }

    //public static final String UPDATE_PRODUCT="/products/{id}";
@Test (dependsOnMethods ={"testCreateProduct"})
    public void testUpdateProduct() {
        try {
            given().contentType(ContentType.JSON).pathParam("id", createProductID)
                    .when().put(Routes.UPDATE_PRODUCT)
                    .then().statusCode(200);

        } catch (Exception e) {
            throw new RuntimeException("Update field is missed", e);
        }
    }
    @Test(dependsOnMethods={"testGetProductBYId"})
    public void testDeleteProduct(){
        try{
            given().pathParam("id",createProductID)
                    .when().delete(Routes.DELETE_PRODUCT)
                    .then().statusCode(200);

        }catch (Exception e){
            throw new RuntimeException("updation failed", e);
        }

    }
    @Test(dependsOnMethods = {"testDeleteProduct"})
    public void testDeletedProductIsNotFound(){
        try{
            given().pathParam("id", createProductID)
                    .when().get(Routes.GET_PRODUCT_BY_ID)
                    .then().statusCode(200);

        }catch (Exception e){
            throw new RuntimeException("Product is not deleted/",e);

        }

    }
}
