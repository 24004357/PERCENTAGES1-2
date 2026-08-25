/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentage2;

/**
 *
 * @author 24004357
 */
   import java.util.Scanner;
public class Percentage2 {

    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Enter x:");
        double x = input.nextDouble();
        System.out.println("Enter y: ");
        double y = input.nextDouble();
        double percentage = computerPercentage(x,y);
        System.out.println(x + " is " + percentage + "%" + "of" + y);
    }
    public static double computerPercentage(double a, double b){
        return (a/b)*100;
    }
}
