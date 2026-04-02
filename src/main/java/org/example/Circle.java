package org.example;

/**
 * Circle class that extends GeometricObject class and implements Comparable interface of Circle
*/
public class Circle extends GeometricObject implements Comparable<Circle> {
    private double radius;

    // no-arg constructor
    public Circle() {

    }

    // Radius constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // getter
    public double getRadius() {
        return radius;
    }

    // setter
    public void setRadius(double radius) {
        this.radius = radius;
    }


    // override of getArea from GeometricObject
    @Override
    public double getArea() {
        return radius * radius * Math.PI;
    }

    // override of getPerimeter from GeometricObject
    @Override
    public double getPerimeter() {
        return 2 * radius * Math.PI;
    }

    // getDiameter method for circle
    public double getDiameter() {
        return 2 * radius;
    }

    // prints a string for circle-specific data
    public void printCircle() {
        System.out.println("The circle is created " + getDateCreated() +
                " and the radius is " + radius);
    }

    // overriding equals from Object class
    @Override
    public boolean equals(Object o) {
        // check if object is an instance of circle
        if ((!(o instanceof Circle))) {
            // it can't be equal if it's not a circle, maybe this should be an error
            return false;
        }

        // return boolean of o cast to Circle and compare radii
        return radius == ((Circle) o).radius;
    }

    // implementing compareTo method from Comparable interface
    @Override
    public int compareTo(Circle o) {

        // if radius is greater than, return 1, less than return -1, equal return 0 like normal
        if (radius > o.radius) {
            return 1;
        } else if (radius < o.radius) {
            return -1;
        }
        return 0;
    }
}
