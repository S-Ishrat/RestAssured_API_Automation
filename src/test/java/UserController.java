import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.apache.commons.configuration.ConfigurationException;
import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import static io.restassured.RestAssured.given;

public class UserController {
   // public class UserController {
        Properties prop;
        public UserController(Properties prop){
            this.prop=prop;

        }

    //@Test
    public Response adminLogin(UserModel userModel) throws ConfigurationException {
        RestAssured.baseURI="https://dmoney.roadtocareer.net";
        Response res=given().contentType("application/json").body(userModel).when().post("/user/login");
        return res;

    }

public Response usercreate(UserModel userModel) throws IOException {
            RestAssured.baseURI="https://dmoney.roadtocareer.net";
            Response res=given().contentType("application/json").header("Authorization","bearer "+prop.getProperty("token")).header("X-AUTH-SECRET-KEY",prop.getProperty("secretkey")).body(userModel).when().post("/user/create");
    return res;
}

}
