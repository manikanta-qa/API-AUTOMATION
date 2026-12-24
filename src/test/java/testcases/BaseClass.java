package testcases;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import routes.Routes;
import utils.ConfigReader;

public class BaseClass {
    ConfigReader configReader;

    @BeforeClass (alwaysRun = true)
    public void setUp() {

        RestAssured.baseURI = Routes.BASE_URL;
       configReader = new ConfigReader();


    }
}
