/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lectureonesec3;

import java.util.Scanner;

/**
 *
 * @author student
 */
public class FahtoCel {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("input your Fahrenheit: ");
        double Fah =in.nextDouble();
        double Cels = (Fah-32)*(5.0/9.0);
        System.out.println(String.format("%.2f", Cels));
    }
    
}
