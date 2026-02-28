package Utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadProperties {
	public static String getData(String key) throws IOException {
        Properties prop = new Properties();

        try (FileInputStream fis = new FileInputStream("src/test/resources/Login.properties")) {
            prop.load(fis);
        }

        String data = prop.getProperty(key);
        if (data == null) {
            throw new RuntimeException("Key \"" + key + "\" not found in properties file.");
        }

        return data;
    }
}
