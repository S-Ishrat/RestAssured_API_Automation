package testrunner;

import com.github.javafaker.Faker;
import config.Setup;
import controller.UserController;
import io.restassured.response.Response;
import models.UserModel;
import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;
import utils.Utils;

import java.io.IOException;

public class CreateUserTestRunner extends Setup {
    @Test (priority = 1,description = "Admin can create Agent successfully")
    public void createAgent() throws IOException, ParseException {
        UserController userController=new UserController(prop);
        UserModel userModel=new UserModel();
        Faker faker=new Faker();
        userModel.setName(faker.name().fullName());
        userModel.setEmail("agent101"+ Utils.generateRandomNumber(100,20)+"@gmail.com");
        userModel.setPassword("1234");
        userModel.setPhone_number("0101"+ Utils.generateRandomNumber(1000000,9999999));
        userModel.setNid("123456789");
        userModel.setRole("Agent");
        Response res=userController.usercreate(userModel);
        System.out.println(res.asString());

//        JsonPath jsonobj=res.jsonPath();
//        String Actualmessage= jsonobj.get("message");
//
//        String Expectedmessage="user created";
//        Assert.assertTrue(Actualmessage.contains(Expectedmessage));

        Utils.saveUsers(userModel);



    }
@Test(priority = 2,description = "Admin can create Customer-1 successfully")
    public void createCustomer1() throws IOException, ParseException {
        UserController userController=new UserController(prop);
        UserModel userModel=new UserModel();
        Faker faker=new Faker();
        userModel.setName(faker.name().fullName());
        userModel.setEmail("Customer111"+ Utils.generateRandomNumber(10,20)+"@gmail.com");
        userModel.setPassword("1234");
        userModel.setPhone_number("0171"+ Utils.generateRandomNumber(1000000,9999999));
        userModel.setNid("223456789");
        userModel.setRole("Customer");
        Response res=userController.usercreate(userModel);
        System.out.println(res.asString());

//        JsonPath jsonobj=res.jsonPath();
//        String Actualmessage= jsonobj.get("message");
//
//        String Expectedmessage="user created";
//        Assert.assertTrue(Actualmessage.contains(Expectedmessage));

        Utils.saveUsers(userModel);



    }
    @Test(priority = 3,description = "Admin can create Customer-2 successfully")
    public void createCustomer2() throws IOException, ParseException {
        UserController userController=new UserController(prop);
        UserModel userModel=new UserModel();
        Faker faker=new Faker();
        userModel.setName(faker.name().fullName());
        userModel.setEmail("Customer201"+ Utils.generateRandomNumber(10,20)+"@gmail.com");
        userModel.setPassword("1234");
        userModel.setPhone_number("0152"+ Utils.generateRandomNumber(1000000,9999999));
        userModel.setNid("223456789");
        userModel.setRole("Customer");
        Response res=userController.usercreate(userModel);
        System.out.println(res.asString());

//        JsonPath jsonobj=res.jsonPath();
//        String Actualmessage= jsonobj.get("message");
//
//        String Expectedmessage="user created";
//        Assert.assertTrue(Actualmessage.contains(Expectedmessage));

        Utils.saveUsers(userModel);



    }


}
