package com.mycompany.app;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

class FactorizerImpl implements Factorizer {

    // Lazy singleton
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
        Stream.of(args).forEach(arg -> {
            try {
                int n = Integer.parseInt(arg);

                List<Integer> factors = factorize(n);

                boolean isPrime = factors.size() == 1;

                System.out.printf(
                    " - n=%d -> %s%s%n",
                    n,
                    factors,
                    isPrime ? " (prime number)" : ""
                );

            } catch (NumberFormatException e) {
                System.out.println("Invalid input: " + arg);
            }
        });
    }

    @Override
    public List<Integer> factorize(Integer n) {
        List<Integer> factors = new ArrayList<>();

        if (n == null || n <= 1) {
            return factors;
        }

        int num = n;

        for (int i = 2; i * i <= num; i++) {
            while (num % i == 0) {
                factors.add(i);
                num /= i;
            }
        }

        if (num > 1) {
            factors.add(num);
        }

        return factors;
    }
}