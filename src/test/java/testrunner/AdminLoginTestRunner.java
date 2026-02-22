package testrunner;

import config.Setup;
import controller.UserController;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import models.UserModel;
import org.apache.commons.configuration.ConfigurationException;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.Utils;

public class AdminLoginTestRunner extends Setup {
    @Test
    public void adminlogin() throws ConfigurationException {
        UserController userController=new UserController(prop);
        UserModel userModel=new UserModel();
        userModel.setEmail("admin@dmoney.com");
        userModel.setPassword("1234");
        Response res=userController.adminLogin(userModel);

        JsonPath jsonobj=res.jsonPath();
        String token=jsonobj.get("token");
        Utils.setEnv("token",token);
        //String message=jsonobj.get("message");

        String messageActual = jsonobj.get("message");
        String messageExpected = "Login successful";
        Assert.assertTrue(messageActual.contains(messageExpected));
        //Assert.assertEquals(jsonobj.get("message"),"login successful");


    }

}
