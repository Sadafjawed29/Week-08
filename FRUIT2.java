/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week8;

/**
 *
 * @author HP
 */
 class FRUIT22 {
    String color;
    String taste;
    double price;

    void setDetails(String c, String t, double p) {
        color = c;
        taste = t;
        price = p;
    }

    void display() {
        System.out.println("Color: " + color);
        System.out.println("Taste: " + taste);
        System.out.println("Price: " + price);
        System.out.println("-----------------------");
    }
}

public class FRUIT2 {
    public static void main(String[] args) {
        FRUIT22 fruit1 = new FRUIT22();
        fruit1.setDetails("Red", "Sweet", 120.50);

        FRUIT22 fruit2 = new FRUIT22();
        fruit2.setDetails("Yellow", "Sour", 80.25);

        FRUIT22 fruit3 = new FRUIT22();
        fruit3.setDetails("Green", "Tangy", 95.00);

        fruit1.display();
        fruit2.display();
        fruit3.display();
    }
}
