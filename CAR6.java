/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week8;

/**
 *
 * @author HP
 */
class CAR {
    private String model;
    private String color;
    private double price;

    CAR() {
        this("Default Model");
    }

    CAR(String model) {
        this(model, "Unknown"); 
    }
    
    CAR(String model, String color) {
        this.model = model;
        this.color = color;
        this.price = 0.0;
    }

    public void setDetails(double price) {
        this.price = price;
    }

    public String getModel() { return model; }
    public String getColor() { return color; }
    public double getPrice() { return price; }

    public void display() {
        System.out.println("Model: " + model);
        System.out.println("Color: " + color);
        System.out.println("Price: " + price);
        System.out.println("-----------------------");
    }
}

public class CAR6 {
    public static void main(String[] args) {
        
        CAR car1 = new CAR();
        CAR car2 = new CAR("Tesla Model S");
        CAR car3 = new CAR("BMW X5", "Black");
        
        car1.setDetails(50000);
        car2.setDetails(75000);
        car3.setDetails(90000);

        car1.display();
        car2.display();
        car3.display();
    }
}
