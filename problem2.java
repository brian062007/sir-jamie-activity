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
public class problem2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter an angle in degrees: ");
        double angle = scanner.nextDouble();

        
        angle = angle % 360;
        if (angle < 0) {
            angle += 360;
        }
       
        if (angle == 0 || angle == 180) {
        System.out.println("Angle lies on the X-axis.");
        System.out.println("sin = 0, cos = " + (angle == 0 ? "+1" : "-1") + ", tan = 0");
        } else if (angle == 90 || angle == 270) {
        System.out.println("Angle lies on the Y-axis.");
        System.out.println("cos = 0, sin = " + (angle == 90 ? "+1" : "-1"));
        System.out.println("tan is undefined at this angle.");
        } else if (angle > 0 && angle < 90) {
        System.out.println("Quadrant I");
        System.out.println("sin: +, cos: +, tan: +");
        } else if (angle > 90 && angle < 180) {
        System.out.println("Quadrant II");
        System.out.println("sin: +, cos: -, tan: -");
        } else if (angle > 180 && angle < 270) {
        System.out.println("Quadrant III");
        System.out.println("sin: -, cos: -, tan: +");
        } else if (angle > 270 && angle < 360) {
        System.out.println("Quadrant IV");
        System.out.println("sin: -, cos: +, tan: -");
        }
        scanner.close();
        
        }
        }

