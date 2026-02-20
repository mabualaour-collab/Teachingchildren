/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package teachingchildrenproject;

/**
 *
 * @author acc
 */
public class Teachingchildrenproject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Numbers num1 = new Numbers(10);
        Numbers num2 = new Numbers(5);

        ArithmeticOperations operation =
                new ArithmeticOperations(num1, num2, "add");

        operation.calculate();
        operation.displayResult();

        RetryActivity retry = new RetryActivity();
        retry.incrementAttempts();
        retry.retry();
        // TODO code application logic here
  
    } 
}
