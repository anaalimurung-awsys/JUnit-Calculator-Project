package com.apps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@Order (2)
@TestMethodOrder (MethodOrderer.OrderAnnotation.class)
public class CalculatorTest {

    Calculator calc;

    @BeforeAll 
    static void printBeforeAll(){
        System.out.println("Before all tests");
    }
    @BeforeEach 
    void initializeObject(){
        System.out.println("Before each");
        calc = new Calculator();
    }
    @AfterEach 
    void nullifyObject() {
        System.out.println("After each");
        calc = null;
    }
    @AfterAll 
    static void printAfterAll() {
        System.out.println("After all tests");
    }

    @Order (3)
    @Test 
    @DisplayName ("Returns the quotient when dividing two integers")
    void testIntegerDivision_TwoIntegers_ReturnsQuotient() {
        // assign
        int dividend = 10;
        int divisor = 2;
        int expected = 5;

        // act
        int res = calc.integerDivision(dividend, divisor);

        assertEquals(expected, res, "Output should be 5");
    }

    @Order (2)
    @Test
    // @Disabled ("Disabled until #123 is tested")
    void testIntegerDivision_divisionByZero_throwsArithmeticException() {
        int dividend = 2;
        int divisor = 0;

        assertThrows(ArithmeticException.class, () -> {
            calc.integerDivision(dividend, divisor);
        });
    }

    @Order (1)
    @ParameterizedTest
    @MethodSource ("intSubtractionTestParameters")
    void testIntegerSubtraction_TwoIntegers_ReturnsDifference
    (int min, int sub, int expRes) {
        System.out.println("Test valid integers");

        int actualRes = calc.integerSubtraction(min, sub);

        assertEquals(expRes, actualRes, "Expected results: ");
    }

    static Stream<Arguments> intSubtractionTestParameters(){
        return Stream.of(
            Arguments.of(10, 3, 7),
            Arguments.of(5, 2, 3),
            Arguments.of(0, 0, 0)
        );
    }
}
