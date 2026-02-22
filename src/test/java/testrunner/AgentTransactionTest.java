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

public class AgentTransactionTest extends Setup {
    @Test
    public void depositMoneyFromAgenttoCustomer() throws IOException, ParseException {
        String agentphonenumber= Utils.phoneNumber(3);
        String customer1number= Utils.phoneNumber(2);
        int amount=1500;
        TransactionController transactionController=new TransactionController(prop);
        TransactionModel transactionModel=new TransactionModel();
        transactionModel.setFrom_account(agentphonenumber);
        transactionModel.setTo_account(customer1number);
        transactionModel.setAmount(amount);

        Response res=transactionController.deposit(transactionModel);
        JsonPath jsonobj=res.jsonPath();
        String message=jsonobj.get("message");
        System.out.println(message);
        System.out.println(res.asString());


    }
}
