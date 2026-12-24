package routes;

public class Routes {

     public static final String  BASE_URL = "https://fakestoreapi.com/";


     //Products Module
     public static final  String  GET_ALLPRODUCTS = "/products";
     public static final String GET_PRODUCT_BY_ID ="/products/{id}";
     public static final String GET_PRODUCTS_WITH_LIMIT = "/products";
     public static final String GET_PRODUCTS_BY_SORT ="/product?sort={order}";
     public static final String GET_ALL_CATEGORY= "/products/categories";
     public static final String  GET_PRODUCTS_BY_CATEGORY= "/products/category/{category}";
     public static final String CREATE_PRODUCT = "/products";
     public static final String UPDATE_PRODUCT="/products/{id}";
     public static  final String DELETE_PRODUCT = "/products/{id}";





}
