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
public class Financial_APP_compounding {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int month = 6;
        System.out.println("Enter the monthly saving amount: ");
        double deposit = in.nextDouble();
        double balance =0;
        for(int i=0;i<month;i++){
            balance = (deposit + balance)*(1+0.00417);
        }
        System.out.println("After the sixth month, the account value is $"+String.format("%.2f", balance));
    }
}
