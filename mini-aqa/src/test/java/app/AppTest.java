
package app;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {

    @Test
    @DisplayName("Приветствие с обычным именем")
    void greetWithValidName() {
        String name = "Маэль";

        String result = App.greet(name);

        assertEquals("Привет, Маэль!", result);
    }

    @Test
    @DisplayName("Приветствие с пустой строкой")
    void greetWithEmptyName() {
        String name = "";

        String result = App.greet(name);

        assertEquals("Привет, гость!", result);
    }

    @Test
    @DisplayName("Приветствие с null")
    void greetWithNullName() {
        String name = null;

        String result = App.greet(name);

        assertEquals("Привет, гость!", result);
    }
}
