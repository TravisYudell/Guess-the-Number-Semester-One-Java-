public class Main2 {
    public static void main(String[] args) {
        Calculator calc = new Calculator();   // starts at 0

        calc.add(10);        // 10
        calc.multiply(3);    // 30
        calc.divide(2);      // 15

        System.out.println("Current value: " + calc.getValue());

        calc.memoryAdd();    // memory = 15
        calc.clear();        // current = 0
        calc.memoryRecall(); // current = 15

        System.out.println("After memory recall: " + calc.getValue());
    }
}

