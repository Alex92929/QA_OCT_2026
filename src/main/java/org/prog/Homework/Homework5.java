package org.prog.Homework;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Homework5 {
    public static void main(String[] args) {
        List<Phone> phones = new ArrayList<>();

        Phone android = new Android("Galaxy S24", "Black");
        android.addContact("Bob", "123456789");
        android.addContact("Alice", "987654321");

        Phone apple = new Apple("iPhone 15", "White");
        apple.addContact("Charlie", "5551234");

        phones.add(android);
        phones.add(apple);

        for (Phone phone : phones) {
            if (phone.model == null || phone.color == null) {
                throw new MyPhoneException("Phone has null model or null color!");
            }
            phone.unlock();
            phone.call();
        }

        System.out.println(android.getNumberByName("Bob"));
        System.out.println(android.getNameByNumber("123456789"));
        System.out.println(android.getNumberByName("Unknown"));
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
    protected String model;
    protected String color;
    protected Map<String, String> contacts = new HashMap<>();

    public Phone(String model, String color) {
        this.model = model;
        this.color = color;
    }

    public void addContact(String name, String number) {
        contacts.put(name, number);
    }

    public String getNumberByName(String name) {
        return contacts.getOrDefault(name, "Not found");
    }

    public String getNameByNumber(String number) {
        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            if (entry.getValue().equals(number)) {
                return entry.getKey();
            }
        }
        return "Not found";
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
