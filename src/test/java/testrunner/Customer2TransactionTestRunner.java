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

public class Customer2TransactionTestRunner extends Setup {
    //@Test(priority = 1,description = "Customer-2 can payment to marchant")
    public void PaymenttoMerchant() throws IOException, ParseException {
        String customer2phonenumber= Utils.phoneNumber(1);
        String marchantphonenumber="01763740913";
        int amount=50;
        TransactionController transactionController=new TransactionController(prop);
        TransactionModel transactionModel=new TransactionModel();
        transactionModel.setFrom_account(customer2phonenumber);
        transactionModel.setTo_account(marchantphonenumber);
        transactionModel.setAmount(amount);

        Response res=transactionController.payment(transactionModel);
        JsonPath jsonobj=res.jsonPath();
        String message=jsonobj.get("message");
        System.out.println(message);
        System.out.println(res.asString());
    }
    @Test
    public void checkCustomer2Balance() throws IOException, ParseException {
        TransactionController transactionController=new TransactionController(prop);
        TransactionModel transactionModel=new TransactionModel();
        String customer2number= Utils.phoneNumber(1);
        Response res=transactionController.checkBalance(customer2number);
        JsonPath jsonobj=res.jsonPath();
        String message=jsonobj.get("message");
        System.out.println(message);
        System.out.println(res.asString());


    }

}
