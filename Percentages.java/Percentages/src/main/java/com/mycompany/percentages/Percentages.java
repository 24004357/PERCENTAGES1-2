/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages;

/**
 *
 * @author 24004357
 */
public class Percentages {

    public static void main(String[] args) {
        
        double a = 2.0;
        double b = 5.0;
        
        computerPercentage(a,b);
    }
    public static void computerPercentage(double a, double b) {
                                           double percentage = (a/b)*100;
           
        
        System.out.println("2.0 is" + percentage + "of 5.0");
    }
}
