package com.mycompany.app;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

class FactorizerImpl implements Factorizer {

    private static FactorizerImpl instance;

    private FactorizerImpl() {}

    static FactorizerImpl getInstance() {
        if (instance == null) {
            instance = new FactorizerImpl();
        }
        return instance;
    }

    @Override
    public void run(String[] args) {

        System.out.println("Hello Factorizer!");

        Stream.of(args).forEach(arg -> {
            try {

                long n = Long.parseLong(arg);

                List<Long> factors = factorize(n);

                boolean isPrime = (n > 1 && factors.size() == 1 && factors.get(0) == n);

                System.out.print(" - n=" + n + " -> " + factors);

                if (isPrime) {
                    System.out.print(" (isPrime)");
                }

                System.out.println();

            } catch (NumberFormatException e) {
                System.out.println("Invalid input: " + arg);
            }
        });
    }

@Override
public List<Long> factorize(Long n) {

    List<Long> factors = new ArrayList<>();

    if (n == null || n <= 1) {
        return factors;
    }

    long num = n;

    // factor 2
    while (num % 2 == 0) {
        factors.add(2L);
        num /= 2;
    }

    // odd factors
    for (long i = 3; i * i <= num; i += 2) {

        while (num % i == 0) {
            factors.add(i);
            num /= i;
        }
    }

    // remaining prime factor
    if (num > 1) {
        factors.add(num);
    }

    return factors;
    }
}