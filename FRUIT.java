/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week8;

/**
 *
 * @author HP
 */
class FRUIT1 {
    String color;
    String taste;
    double price;

    void display() {
        System.out.println("Color: " + color);
        System.out.println("Taste: " + taste);
        System.out.println("Price: " + price);
        System.out.println("-----------------------");
    }
}

public class FRUIT {
    public static void main(String[] args) {
        FRUIT1 fruit1 = new FRUIT1();
        fruit1.color = "Red";
        fruit1.taste = "Sweet";
        fruit1.price = 120.50;

        FRUIT1 fruit2 = new FRUIT1();
        fruit2.color = "Yellow";
        fruit2.taste = "Sour";
        fruit2.price = 80.25;

        FRUIT1 fruit3 = new FRUIT1();
        fruit3.color = "Green";
        fruit3.taste = "Tangy";
        fruit3.price = 95.00;

        fruit1.display();
        fruit2.display();
        fruit3.display();
    }
}