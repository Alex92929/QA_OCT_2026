package org.prog.Homework;
import java.util.ArrayList;
import java.util.List;

public class Homework4 {
    public static void main(String[] args) {
        List<Phone> phones = new ArrayList<>();

        phones.add(new Android("Galaxy S24", "Black"));
        phones.add(new Apple("iPhone 15", "White"));
        phones.add(new Android("Pixel 8", "Blue"));
        phones.add(new Apple("iPhone 14", "Midnight"));
        phones.add(new Android("Galaxy A55", "Silver"));
        phones.add(new Apple("iPhone 13", "Green"));
        phones.add(new Android("OnePlus 12", "Black"));
        phones.add(new Apple("iPhone 16", "Pink"));
        phones.add(new Android("Nothing Phone 2", "White"));
        phones.add(new Apple("iPhone SE", "Red"));
// gonna be honest at this part just asked AI to generate ALL this different Phones lol.
//  other stuff made by me
        for (Phone phone : phones) {
            if (phone.model == null || phone.color == null) {
                throw new MyPhoneException("Phone has null model or null color!");
            }
            phone.unlock();
            phone.call();
        }
    }
}

class MyPhoneException extends RuntimeException {
    public MyPhoneException(String message) {
        super(message);
    }
}

interface IPhone {
    void unlock();
    void call();
}

abstract class Phone implements IPhone {
     String model;
     String color;

    public Phone(String model, String color) {
        this.model = model;
        this.color = color;
    }
}

class Android extends Phone {
    public Android(String model, String color) {
        super(model, color);
    }

    @Override
    public void unlock() {
        System.out.println("Android (" + model + ", " + color + ") unlocks with fingerprint");
    }

    @Override
    public void call() {
        System.out.println("Android (" + model + ", " + color + ") is calling...");
    }
}

class Apple extends Phone {
    public Apple(String model, String color) {
        super(model, color);
    }

    @Override
    public void unlock() {
        System.out.println("Apple (" + model + ", " + color + ") unlocks with Face ID");
    }

    @Override
    public void call() {
        System.out.println("Apple (" + model + ", " + color + ") is calling...");
    }
}
