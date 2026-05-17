package device;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

abstract class Device {

    private String name;
    private double price;

    public Device(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    final void power() {
        System.out.println(getName() + " is ON");
    }

    static void info() {
        System.out.println("Electronic Devices");
    }

    abstract void function();
}

class Phone extends Device {

    private String brand;

    public Phone(String name, double price, String brand) {
        super(name, price);
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    @Override
    void function() {
        System.out.println(getName() + " makes calls");
        System.out.println("Brand: " + brand);
        System.out.println("Price: $" + getPrice());
    }

    static void info() {
        System.out.println("Phone Information");
    }
}

class Laptop extends Device {

    private int ram;

    public Laptop(String name, double price, int ram) {
        super(name, price);
        this.ram = ram;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    @Override
    void function() {
        System.out.println(getName() + " runs programs");
        System.out.println("RAM: " + ram + "GB");
        System.out.println("Price: $" + getPrice());
    }
}

final class Lab {

    void show() {
        System.out.println("Final Lab Class");
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Device> devices = new ArrayList<>();

        try {

            System.out.print("Enter phone name: ");
            String phoneName = input.nextLine();

            System.out.print("Enter phone price: ");
            double phonePrice = input.nextDouble();
            input.nextLine();

            System.out.print("Enter phone brand: ");
            String brand = input.nextLine();

            Device p = new Phone(phoneName, phonePrice, brand);
            devices.add(p);

            System.out.print("\nEnter laptop name: ");
            String laptopName = input.nextLine();

            System.out.print("Enter laptop price: ");
            double laptopPrice = input.nextDouble();

            System.out.print("Enter RAM size: ");
            int ram = input.nextInt();
            input.nextLine();

            Device l = new Laptop(laptopName, laptopPrice, ram);
            devices.add(l);


            System.out.println("\n===== DEVICE INFORMATION =====");
            for (Device d : devices) {
                d.function();
                d.power();
                System.out.println("-------------------");
            }

            Device.info();
            Phone.info();


            Lab lab = new Lab();
            lab.show();

        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter the correct data type.");
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error occurred.");
            System.out.println("Error: " + e.getMessage());
        } finally {
            input.close();
            System.out.println("Program Ended.");
        }
    }
}