package de.factorizer;

public class App {

    public static void main(String[] args) {

        Factorizer factorizer = Factorizer.getInstance();

        for (String arg : args) {
            long n = Long.parseLong(arg);
            System.out.println(n + " -> " + factorizer.factorize(n));
        }
    }
}