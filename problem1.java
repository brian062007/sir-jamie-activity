/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package brian.java;
import java.util.Scanner;
import static java.lang.Math.*;

/**
 *
 * @author Student
 */
public class problem1 {
       public static void main(String[] args) {
           Scanner scanner = new Scanner(System.in);
           
        System.out.print("Enter an angle in degrees: ");
        double degrees = scanner.nextDouble();
        
          System.out.println("Choose a function:");
          System.out.println("1: Sine");
          System.out.println("2: Cosine");
          System.out.println("3: Tangent");
          System.out.println("4: All three");
          int choice = scanner.nextInt();
    
          double radians = Math.toRadians(degrees);
         
          switch (choice) {
          case 1:
          System.out.println("sin(" + degrees + "°) = " + Math.sin(radians));
          break;
          case 2:
          System.out.println("cos(" + degrees + "°) = " + Math.cos(radians));
          break;
          case 3:
          checkAndPrintTangent(degrees, radians);
          break;
          case 4:
          System.out.println("sin(" + degrees + "°) = " + Math.sin(radians));
          System.out.println("cos(" + degrees + "°) = " + Math.cos(radians));
          checkAndPrintTangent(degrees, radians);
          break;
         default:
         System.out.println("Invalid choice. Please restart and try again.");
        }
        
        scanner.close();
        }
       
        private static void checkAndPrintTangent(double degrees, double radians) {
        if (isNear(degrees, 90) || isNear(degrees, 270)) {
        System.out.println("tan(" + degrees + "°) is undefined (near vertical asymptote).");
        }
        else{
        System.out.println("tan(" + degrees + "°) = " + Math.tan(radians));
        }
        }
       
        private static boolean isNear(double degrees, double target) {
        return Math.abs(degrees - target) <= 1;
        
         //1. Why do we need to convert angles from degrees to radians?
        // because Java’s Math trigonometric functions use radians, not degrees, so conversion ensures correct calculations.       
       //2.  What makes tangent undefined at certain angles?
      // Tangent is undefined when cosines equals zero, which happens at 90degree and 270degree.
     //3. How could you modify this program to also calculate reciprocal functions (cosecant, secant, cotangemt)?
    // You could add options to compute reciprocals by taking 1/sin(x), 1/cos(x), 1/tan(x) while checking for division by zero.
        
        }
        }




