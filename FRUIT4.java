/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week8;

/**
 *
 * @author HP
 */
class FRUIT44 {
    String color;
    String taste;
    double price;

    FRUIT44() {
        color = "Unknown";
        taste = "Unknown";
        price = 0.0;
    }

    FRUIT44(String c) {
        color = c;
        taste = "Unknown";
        price = 0.0;
    }

    FRUIT44(String c, String t) {
        color = c;
        taste = t;
        price = 0.0;
    }

    void display() {
        System.out.println("Color: " + color);
        System.out.println("Taste: " + taste);
        System.out.println("Price: " + price);
        System.out.println("-----------------------");
    }
}

public class FRUIT4 {
    public static void main(String[] args) {
        FRUIT44 fruit1 = new FRUIT44();
        FRUIT44 fruit2 = new FRUIT44("Red");
        FRUIT44 fruit3 = new FRUIT44("Yellow", "Sweet");

        fruit1.display();
        fruit2.display();
        fruit3.display();
    }
}
