import com.fasterxml.jackson.databind.util.JSONPObject;
import groovy.json.JsonParser;
import org.apache.commons.configuration.ConfigurationException;
import org.apache.commons.configuration.PropertiesConfiguration;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.*;

public class Utils {
    public static void setEnv(String key,String value) throws ConfigurationException {
        PropertiesConfiguration config=new PropertiesConfiguration("./src/test/resources/config.properties");
        config.setProperty(key,value);
        config.save();
    }

    public static int generateRandomNumber(int min,int max){
        double randomnumber=Math.random()*(max-min)+min;
        return (int)randomnumber;
    }

    public static void saveUsers(UserModel userModel) throws IOException, ParseException {
        String filepath="./src/test/resources/users.json";
        JSONParser jsonParser=new JSONParser();
        JSONArray jsonArray= (JSONArray) jsonParser.parse(new FileReader(filepath));
        JSONObject jsonObject=new JSONObject();
        jsonObject.put("name",userModel.getName());
        jsonObject.put("email",userModel.getEmail());
        jsonObject.put("phone_number",userModel.getPhone_number());
        jsonObject.put("role",userModel.getRole());

        jsonArray.add(jsonObject);

        FileWriter fw=new FileWriter(filepath);
        fw.write(jsonArray.toString());
        fw.flush();
        fw.close();

    }

    public static String phoneNumber(int index) throws IOException, ParseException {
        String filepath="./src/test/resources/users.json";
        JSONParser jsonParser=new JSONParser();
        JSONArray jsonArray= (JSONArray) jsonParser.parse(new FileReader(filepath));
        JSONObject jsonObject= (JSONObject) jsonArray.get(jsonArray.size()-index);
        return jsonObject.get("phone_number").toString();

    }
}
