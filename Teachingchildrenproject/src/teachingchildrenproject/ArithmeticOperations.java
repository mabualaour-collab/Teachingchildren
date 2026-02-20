package teachingchildrenproject;

public class ArithmeticOperations {

    private final Numbers firstNumber;
    private final Numbers secondNumber;
    private final String operationType;
    private float result;

    public ArithmeticOperations(Numbers first, Numbers second, String type) {
        this.firstNumber = first;
        this.secondNumber = second;
        this.operationType = type;
    }

    public void calculate() {

        int a = firstNumber.getNumberValue();
        int b = secondNumber.getNumberValue();

        switch (operationType) {
            case "add":
                result = a + b;
                break;

            case "subtract":
                result = a - b;
                break;

            case "multiply":
                result = a * b;
                break;

            case "divide":
                if (b != 0)
                    result = (float) a / b;
                else
                    System.out.println("Cannot divide by zero!");
                break;

            default:
                System.out.println("Invalid Operation");
        }
    }

    public void displayResult() {
        System.out.println("Result = " + result);
    }
}