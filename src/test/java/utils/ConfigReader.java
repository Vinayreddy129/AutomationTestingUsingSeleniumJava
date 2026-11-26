package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;

    static {
        try {
            String filePath = "src/main/resources/config.properties";
            FileInputStream file = new FileInputStream(filePath);
            properties = new Properties();
            properties.load(file);
            System.out.println(file);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}