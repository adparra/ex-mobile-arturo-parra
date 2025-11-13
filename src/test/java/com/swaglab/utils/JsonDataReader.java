package com.swaglab.utils;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class JsonDataReader {

    private static final String TEST_DATA_PATH = "src/test/resources/testdata/testdata.json";
    private static JSONObject testData;

    static {
        loadTestData();
    }

    private static void loadTestData() {
        JSONParser parser = new JSONParser();
        try {
            testData = (JSONObject) parser.parse(new FileReader(TEST_DATA_PATH));
        } catch (IOException | ParseException e) {
            throw new RuntimeException("Error al cargar datos de prueba desde: " + TEST_DATA_PATH, e);
        }
    }

    public static Map<String, String> getUserCredentials(String userType) {
        JSONArray users = (JSONArray) testData.get("users");

        for (Object userObj : users) {
            JSONObject user = (JSONObject) userObj;
            if (userType.equalsIgnoreCase((String) user.get("userType"))) {
                Map<String, String> credentials = new HashMap<>();
                credentials.put("username", (String) user.get("username"));
                credentials.put("password", (String) user.get("password"));
                return credentials;
            }
        }

        throw new IllegalArgumentException("No se encontró usuario con tipo: " + userType);
    }

    public static int getImplicitWait() {
        JSONObject testConfig = (JSONObject) testData.get("testConfig");
        return ((Long) testConfig.get("implicitWait")).intValue();
    }

}
