package org.example;

public class Medication {
   private String name;
   private double price;
   private int avalibility;

    public Medication(String name, double price, int avalibility) {
        this.name = name;
        this.price = price;
        this.avalibility = avalibility;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getAvalibility() {
        return avalibility;
    }

    @Override
    public String toString() {
        return "Medication{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", avalibility=" + avalibility +
                '}';
    }
}
