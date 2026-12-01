package app;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public class App {
    public static void main(String[] args) {
        Properties properties = new Properties();
        String name = "";

        try (InputStream input = App.class.getClassLoader().getResourceAsStream("app.properties")) {
            if (input == null) {
                System.out.println("Файл не найден!");
                return;
            }
            properties.load(new InputStreamReader(input, StandardCharsets.UTF_8));
            name = properties.getProperty("student.name");
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println(greet(name));

    }

    static String greet(String name) {
        if (name == null || name.isEmpty())
            return "Привет, гость!";
        return "Привет, " + name + "!";
    }
}