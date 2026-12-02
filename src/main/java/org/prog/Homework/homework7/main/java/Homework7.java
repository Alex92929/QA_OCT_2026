package org.prog.Homework.homework7.main.java;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Homework7 {
    public static void main(String[] args) {
        Phone android = new Android("Galaxy S24", "Black");
        android.addContact(new Contact("Bob", "123456789"));
        android.addContact(new Contact("Alice", "987654321"));

        Phone apple = new Apple("iPhone 15", "White");
        apple.addContact(new Contact("Charlie", "5551234"));

        android.unlock();
        android.call();

        System.out.println(android.getNumberByName("Bob"));
        System.out.println(android.getNameByNumber("123456789"));
        System.out.println(android.getNumberByName("Unknown"));
    }
}

class Contact {
    private String name;
    private String phoneNumber;

    public Contact(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Contact contact = (Contact) o;
        return Objects.equals(name, contact.name) && Objects.equals(phoneNumber, contact.phoneNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, phoneNumber);
    }
}

interface IPhone {
    void unlock();
    void call();
}

abstract class Phone implements IPhone {
    protected String model;
    protected String color;
    protected Set<Contact> contacts = new HashSet<>();

    public Phone(String model, String color) {
        this.model = model;
        this.color = color;
    }

    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    public String getNumberByName(String name) {
        for (Contact contact : contacts) {
            if (contact.getName().equals(name)) {
                return contact.getPhoneNumber();
            }
        }
        return "Not found";
    }

    public String getNameByNumber(String number) {
        for (Contact contact : contacts) {
            if (contact.getPhoneNumber().equals(number)) {
                return contact.getName();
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
