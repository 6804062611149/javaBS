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
public class TriangleSpace {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        System.out.println("Enter three points for a triangle:");
        double x1= in.nextDouble();
        double y1= in.nextDouble();
        double x2= in.nextDouble();
        double y2= in.nextDouble();
        double x3= in.nextDouble();
        double y3= in.nextDouble();
        double side1,side2,side3,s,area;
        side1 = Math.sqrt((Math.pow((x1-x2),2)+Math.pow((y1-y2),2)));
        side2 = Math.sqrt((Math.pow((x2-x3),2)+Math.pow((y2-y3),2)));
        side3 = Math.sqrt((Math.pow((x1-x3),2)+Math.pow((y1-y3),2)));
        s = (side1+side2+side3)/2;
        area =Math.sqrt(s*(s-side1)*(s-side2)*(s-side3));
        System.out.println(String.format("The area of the triangle is: %.1f",area));
    }
    
}
