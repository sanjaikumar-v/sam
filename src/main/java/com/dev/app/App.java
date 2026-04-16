package com.dev.app;
public class App {
    public static void main(String[] args) {
        System.out.println("Sum: " + add(10, 5));
        System.out.println("Is 7 Even? " + isEven(7));
    }
    public static int add(int a, int b) { return a + b; }
    public static boolean isEven(int n) { return n % 2 == 0; }
}