package com.pluralsight;

public class Room {

    private int numberOfBeds;
    private double price;
    private boolean isOccupied;
    private boolean isDirty;


    public boolean isDirty() {
        return isDirty;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public double getPrice() {
        return price;
    }

    public Room(int numberOfBeds) {
        this.numberOfBeds = numberOfBeds;
        this.price = price;
        this.isOccupied = isOccupied;
        this.isDirty = isDirty;

    }

    public boolean IsAvailable() {
        if (isOccupied || isDirty) {
            return false;
        }
        else{
           return true;

        }
        return !(isOccupied || isDirty);
    }

    @Override
    public String toString() {
        return "Room{" +
                "isDirty=" + isDirty +
                ", numberOfBeds=" + numberOfBeds +
                ", price=" + price +
                ", isOccupied=" + isOccupied +
                '}';
    }
}
