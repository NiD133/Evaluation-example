public class CalculatorTest {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        
        System.out.println("Running tests...");
        try {
            if (calc.divide(6, 2) != 3) {
                throw new AssertionError("Test 1 Failed: 6 / 2 should be 3");
            }
            
            if (calc.divide(5, 0) != 0) {
                throw new AssertionError("Test 2 Failed: 5 / 0 should return 0 safely");
            }
            
            System.out.println("SUCCESS: All tests passed!");
        } catch (Throwable e) {
            System.out.println("FAILURE: Test failed with exception!");
            e.printStackTrace();
        }
    }
}
