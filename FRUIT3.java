/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week8;

/**
 *
 * @author HP
 */
class FRUIT33 {
    String color;
    String taste;
    double price;

    FRUIT33 (String c, String t, double p) {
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

public class Fruit3 {
    public static void main(String[] args) {
        FRUIT33 fruit1 = new FRUIT33("Red", "Sweet", 120.50);
        FRUIT33 fruit2 = new FRUIT33("Yellow", "Sour", 80.25);
        FRUIT33 fruit3 = new FRUIT33("Green", "Tangy", 95.00);

        fruit1.display();
        fruit2.display();
        fruit3.display();
    }
}
