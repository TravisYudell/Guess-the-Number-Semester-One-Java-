public class Calculator {

        // ------------------
        // State (instance variables)
        // ------------------

        // The current value stored in the calculator (like the screen display)
        private double currentValue;

        // Memory value (like the M+ and MRC buttons on physical calculators)
        private double memory;


        // ------------------
        // Constructors
        // ------------------

        // Default constructor — screen starts at 0
        public Calculator() {
            currentValue = 0;
            memory = 0;
        }

        // Constructor that lets you start with a preset value
        public Calculator(double startValue) {
            currentValue = startValue;
            memory = 0;
        }


        // ------------------
        // Basic Operations
        // ------------------

        public void add(double x) {
            currentValue += x;
        }

        public void subtract(double x) {
            currentValue -= x;
        }

        public void multiply(double x) {
            currentValue *= x;
        }

        public void divide(double x) {
            if (x == 0) {
                System.out.println("Error: Division by zero.");
            } else {
                currentValue /= x;
            }
        }


        // ------------------
        // Advanced Operations
        // ------------------

        public void exponent(double power) {
            currentValue = Math.pow(currentValue, power);
        }

        public void sqrt() {
            if (currentValue < 0) {
                System.out.println("Error: Cannot take square root of negative.");
            } else {
                currentValue = Math.sqrt(currentValue);
            }
        }

        public void log() {
            if (currentValue <= 0) {
                System.out.println("Error: Log undefined for zero or negative numbers.");
            } else {
                currentValue = Math.log(currentValue); // natural log (ln)
            }
        }

        public void sin() {
            currentValue = Math.sin(currentValue);
        }

        public void cos() {
            currentValue = Math.cos(currentValue);
        }

        public void tan() {
            currentValue = Math.tan(currentValue);
        }


        // ------------------
        // Memory Functions (like M+, M-, MR)
        // ------------------

        public void memoryAdd() {
            memory += currentValue;
        }

        public void memorySubtract() {
            memory -= currentValue;
        }

        public void memoryRecall() {
            currentValue = memory;
        }

        public void memoryClear() {
            memory = 0;
        }


        // ------------------
        // Accessor Methods
        // ------------------

        public double getValue() {
            return currentValue;
        }

        public void clear() {
            currentValue = 0;
        }
    }

