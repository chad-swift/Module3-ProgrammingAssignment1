package org.example;

// Comparable Circle
// Updated Circle class from the book so it now
// implements Comparable and also overrides
// the Object class' equals method
// Chad Swift
// SDEV200-50P
// Module 3 Assignment 1

public class Test {
    public static void main(String[] args) {
        // create new circles with the same radii
        Circle circle1 = new Circle(40);
        Circle circle2 = new Circle(40);

        // print out Circle information
        System.out.println("Circle 1\n" + circle1);
        circle1.printCircle();

        System.out.println("Circle 2\n" + circle2);
        circle2.printCircle();

        // circles are equal if their radii are the same
        // testing compareTo method
        System.out.println(circle1.compareTo(circle2));
        System.out.println(circle1.equals(circle2));
    }
}