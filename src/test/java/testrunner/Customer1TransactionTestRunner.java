package testrunner;

import config.Setup;
import controller.TransactionController;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import models.TransactionModel;
import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;
import utils.Utils;

import java.io.IOException;

public class Customer1TransactionTestRunner extends Setup {
    @Test(priority = 1,description = "Customer-1 can sendmoney to customer-2")
    public void sendmoneytocustomer2() throws IOException, ParseException {
        String customer2phonenumber= Utils.phoneNumber(1);
        String customer1number= Utils.phoneNumber(2);
        int amount=500;
        TransactionController transactionController=new TransactionController(prop);
        TransactionModel transactionModel=new TransactionModel();
        transactionModel.setFrom_account(customer1number);
        transactionModel.setTo_account(customer2phonenumber);
        transactionModel.setAmount(amount);

        Response res=transactionController.sendmoney(transactionModel);
        JsonPath jsonobj=res.jsonPath();
        String message=jsonobj.get("message");
        System.out.println(message);
        System.out.println(res.asString());
    }





}
