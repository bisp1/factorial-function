package com.factorial;

import com.factorial.calculator.FactorialCalculator;
import com.factorial.model.FactorialResult;
import com.factorial.validator.InputValidator;

/**
 * Main Factorial Function that orchestrates the factorial computation.
 * Provides a single entry point for computing factorials with comprehensive error handling.
 *
 * Usage:
 *   FactorialResult result = FactorialFunction.factorial(5);
 *   if (result.isSuccess()) {
 *       System.out.println("5! = " + result.getValue());
 *   } else {
 *       System.out.println("Error: " + result.getError().getMessage());
 *   }
 */
public class FactorialFunction {

    /**
     * Computes the factorial of a given number.
     *
     * Process:
     * 1. Validate input type (must be integer)
     * 2. Validate input range (must be 0-170)
     * 3. Compute factorial using iterative algorithm
     * 4. Return formatted result
     *
     * @param input the number for which to compute factorial
     * @return FactorialResult containing either the computed value or error details
     *
     * Example - Success:
     *   FactorialResult result = FactorialFunction.factorial(5);
     *   // result.isSuccess() == true
     *   // result.getValue() == 120
     *
     * Example - Error (negative):
     *   FactorialResult result = FactorialFunction.factorial(-1);
     *   // result.isSuccess() == false
     *   // result.getError().getCode() == "NEGATIVE_VALUE"
     *
     * Example - Error (type):
     *   FactorialResult result = FactorialFunction.factorial("5");
     *   // result.isSuccess() == false
     *   // result.getError().getCode() == "INVALID_TYPE"
     */
    public static FactorialResult factorial(Object input) {
        // Step 1: Validate input
        FactorialResult validationResult = InputValidator.validate(input);
        if (!validationResult.isSuccess()) {
            return validationResult;
        }

        // Step 2: Extract validated value
        long n = validationResult.getValue();

        // Step 3: Compute factorial
        long result = FactorialCalculator.calculate(n);

        // Step 4: Return formatted success result
        return FactorialResult.success(result);
    }
}
