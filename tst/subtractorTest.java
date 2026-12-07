public class subtractorTest {
    public static void main(String[] args) {
        int result = subtractor.subtract(9, 4);
        if (result != 5) {
            throw new AssertionError("Expected subtraction to return 5");
        }
    }
}
