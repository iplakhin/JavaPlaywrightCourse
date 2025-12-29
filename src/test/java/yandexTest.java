import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class yandexTest extends BaseTest {
    @Test
    void testSearchWithWait() {
        page.navigate("https://ya.ru");
        page.fill("textarea#text", "Playwright");
        page.click("button[type='submit']");
        page.waitForSelector("li.serp-item", new Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.VISIBLE));

        String firstResult = page.textContent("li.serp-item");
        Assertions.assertTrue(firstResult.contains("Playwright"));
    }
}
