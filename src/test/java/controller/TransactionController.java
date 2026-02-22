package controller;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import models.TransactionModel;

import java.io.IOException;
import java.util.Properties;

import static io.restassured.RestAssured.given;

public class TransactionController {
    Properties prop;
    public TransactionController(Properties prop) throws IOException {
        this.prop=prop;
    }

    public Response deposit(TransactionModel transactionModel){
        RestAssured.baseURI="https://dmoney.roadtocareer.net";
        Response res=given().contentType("application/json").
                header("Authorization","bearer "+prop.getProperty("token")).
                header("X-AUTH-SECRET-KEY",prop.getProperty("secretkey"))
                .body(transactionModel)
                .when().post("/transaction/deposit");
        return res;

    }

    public Response sendmoney(TransactionModel transactionModel){
        RestAssured.baseURI="https://dmoney.roadtocareer.net";
        Response res=given().contentType("application/json").
                header("Authorization","bearer "+prop.getProperty("token")).
                header("X-AUTH-SECRET-KEY",prop.getProperty("secretkey"))
                .body(transactionModel)
                .when().post("/transaction/sendmoney");
        return res;

    }

    public Response payment(TransactionModel transactionModel){
        RestAssured.baseURI="https://dmoney.roadtocareer.net";
        Response res=given().contentType("application/json").
                header("Authorization","bearer "+prop.getProperty("token")).
                header("X-AUTH-SECRET-KEY",prop.getProperty("secretkey"))
                .body(transactionModel)
                .when().post("/transaction/payment");
        return res;

    }

    public Response checkBalance(String phonenumber){
        RestAssured.baseURI="https://dmoney.roadtocareer.net";
        Response res=given().contentType("application/json").
                header("Authorization","bearer "+prop.getProperty("token")).
                header("X-AUTH-SECRET-KEY",prop.getProperty("secretkey"))
                .when().get("/transaction/balance/"+phonenumber);
        return res;

    }




}
