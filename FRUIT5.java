/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week8;

/**
 *
 * @author HP
 */
class FRUIT55 {
    String color;
    String taste;
    double price;

    FRUIT55() {
        this("Unknown");
    }

    FRUIT55(String c) {
        this(c, "Unknown"); 
    }

    FRUIT55(String c, String t) {
        this(c, t, 0.0); 
    }

    FRUIT55(String c, String t, double p) {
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

public class FRUIT5 {
    public static void main(String[] args) {
        FRUIT55 fruit1 = new FRUIT55();
        FRUIT55 fruit2 = new FRUIT55("Red");
        FRUIT55 fruit3 = new FRUIT55("Yellow", "Sweet");
        FRUIT55 fruit4 = new FRUIT55("Green", "Tangy", 120.50);

        fruit1.display();
        fruit2.display();
        fruit3.display();
        fruit4.display();
    }
}
