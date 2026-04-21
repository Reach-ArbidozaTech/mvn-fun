package com.mycompany.app;

public class App {
    public static void main(String[] args) {

        Factorizer factorizer = Factorizer.getInstance();

        factorizer.run(args);
    }
}