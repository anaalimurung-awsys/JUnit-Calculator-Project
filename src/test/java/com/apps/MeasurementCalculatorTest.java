package com.apps;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

@Order (1)
public class MeasurementCalculatorTest {
    MeasurementCalculator mcalc;
    
    @BeforeAll 
    static void printBeforeAll(){
        System.out.println("Before all tests");
    }
    @BeforeEach 
    void initializeObject(){
        System.out.println("Before each");
        mcalc = new MeasurementCalculator();
    }
    @AfterEach 
    void nullifyObject() {
        System.out.println("After each");
        mcalc = null;
    }
    @AfterAll 
    static void printAfterAll() {
        System.out.println("After all tests");
    }
    @Test
    void testCentimetersToMeter() {
        double cm = 1500;
        double expectMeters = 15;

        double actualMeters = mcalc.centimetersToMeter(cm);
        assertEquals(expectMeters, actualMeters);
    }
}
