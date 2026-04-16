package oopkel5_kamen.raider;

class OScanner {
    public void scan(OOODriver driver, TransformationEngine engine) {
        try {
            String result = engine.evaluate(driver);
            System.out.println("Result: " + result);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}