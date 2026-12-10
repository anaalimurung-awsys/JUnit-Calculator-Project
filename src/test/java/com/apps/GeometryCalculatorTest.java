package com.apps;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

@Order (3)
public class GeometryCalculatorTest {
    GeometryCalculator gcalc;
    
    @BeforeAll 
    static void printBeforeAll(){
        System.out.println("Before all tests");
    }
    @BeforeEach 
    void initializeObject(){
        System.out.println("Before each");
        gcalc = new GeometryCalculator();
    }
    @AfterEach 
    void nullifyObject() {
        System.out.println("After each");
        gcalc = null;
    }
    @AfterAll 
    static void printAfterAll() {
        System.out.println("After all tests");
    }

    @Test
    void testCalculateRectangleArea_TwoIntegers_ReturnRectArea() {
        double l = 5;
        double w = 15;
        double expectedArea = 75;
        
        double actualArea = gcalc.calculateRectangleArea(l, w);

        assertEquals(expectedArea, actualArea);
    }
}
