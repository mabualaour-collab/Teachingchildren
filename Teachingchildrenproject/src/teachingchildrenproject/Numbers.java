package teachingchildrenproject;

public class Numbers {

    private int numberValue;

    // Constructor
    public Numbers(int value) {
        this.numberValue = value;
    }

    public int getNumberValue() {
        return numberValue;
    }

    public void setNumberValue(int value) {
        this.numberValue = value;
    }

    public void displayNumber() {
        System.out.println("Number = " + numberValue);
    }
}