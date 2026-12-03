public class HelloCiTest {
    public static void main(String[] args) {
        String expectedHeading = "<h1>Hello, CI/CD!</h1>";
        if (!HelloCi.renderPage().contains(expectedHeading)) {
            throw new AssertionError("Expected the page to contain " + expectedHeading);
        }
        System.out.println("HelloCiTest passed");
    }
}
