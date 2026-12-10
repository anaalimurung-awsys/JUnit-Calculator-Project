package com.apps;

public class Calculator {
    public int integerDivision(int dividend, int divisor){
        
        if(divisor == 0) {
            throw new ArithmeticException(
                "Division by 0 is not allowed"
            );
        }

        return dividend / divisor;
    }

    public int integerSubtraction(int minuend, int subtrahend) {
        return minuend - subtrahend;
    }
}
