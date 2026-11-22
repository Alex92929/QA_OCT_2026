package org.prog.Homework;

public class Homework3 {
    public static void main(String[] args) {
        Plane plane = new Plane("PS101", 200, 150);
        plane.printSeatsInfo();
    }
}

class Plane {
    String flightId;
    int maxPassengerSeats;
    int takenPassengerSeats;

    public Plane(String flightId, int maxPassengerSeats, int takenPassengerSeats) {
        this.flightId = flightId;
        this.maxPassengerSeats = maxPassengerSeats;
        this.takenPassengerSeats = takenPassengerSeats;
    }

    public void printSeatsInfo() {
        int percentage = (takenPassengerSeats * 100) / maxPassengerSeats;
        System.out.println("flight number " + flightId + " has " + percentage + "% seats taken");
    }
}
