package de.factorizer;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer;

import static org.junit.jupiter.api.Assertions.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsInAnyOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class FactorizerTests {

    private final Factorizer factorizer = Factorizer.getInstance();

    @Test
    @Order(100)
    void test_n0() {
        assertTrue(factorizer.factorize(0L).isEmpty());
    }

    @Test
    @Order(101)
    void test_n1() {
        assertTrue(factorizer.factorize(1L).isEmpty());
    }

    @Test
    @Order(102)
    void test_n2() {
        assertEquals(List.of(2L), factorizer.factorize(2L));
    }

    @Test
    @Order(103)
    void test_n3() {
        assertEquals(List.of(3L), factorizer.factorize(3L));
    }

    @Test
    @Order(104)
    void test_n4() {
        assertEquals(List.of(2L, 2L), factorizer.factorize(4L));
    }

    @Test
    @Order(105)
    void test_n27() {
        assertEquals(List.of(3L, 3L, 3L), factorizer.factorize(27L));
    }

    @Test
    @Order(106)
    void test_n65536() {
        List<Long> result = factorizer.factorize(65536L);

        assertEquals(16, result.size());
        assertTrue(result.stream().allMatch(x -> x.equals(2L)));
    }

    @Test
    @Order(107)
    void test_n10952347() {
        assertEquals(List.of(7L, 23L, 59L, 1153L),
                factorizer.factorize(10952347L));
    }

    @Test
    @Order(108)
    void test_n100000039() {
        assertEquals(List.of(100000039L),
                factorizer.factorize(100000039L));
    }

    @Test
    @Order(112)
    void test012_factorize_case_n_is_12() {

        long n = 12L;

        List<Long> actual = factorizer.factorize(n);

        assertThat(actual, containsInAnyOrder(2L, 2L, 3L));
    }

    @Test
    @Order(200)
    void test_bulk_cases() {
        Stream.of(1L, 2L, 3L, 4L, 27L)
                .forEach(n -> assertNotNull(factorizer.factorize(n)));
    }

    @Test
    @Order(300)
    void test_corner_cases() {

        assertTrue(factorizer.factorize(0L).isEmpty());

        assertDoesNotThrow(() -> factorizer.factorize(2147483646L));
        assertDoesNotThrow(() -> factorizer.factorize(2147483647L));
    }
}