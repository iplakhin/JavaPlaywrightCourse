import org.junit.jupiter.api.Test;

public class BrowserSizeTest extends BaseTest{

    @Test
    void testBrowserSize() {
        page.setViewportSize(1024, 768);
        page.navigate("https://example.com");
        System.out.println("Размер окна: " + page.viewportSize().width + "на " + page.viewportSize().height);
    }
}
