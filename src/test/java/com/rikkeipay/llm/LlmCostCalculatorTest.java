package com.rikkeipay.llm;

import java.math.BigDecimal;

public class LlmCostCalculatorTest {

    public static void main(String[] args) {
        LlmCostCalculator calculator = new LlmCostCalculator();
        int passed = 0;
        int total = 2;
        System.out.println("Starting Unit Tests for LlmCostCalculator...\n");

        // Test Case 1: input=15000, output=1200
        try {
            System.out.println("[Test Case 1] input=15000, output=1200");
            BigDecimal cost1 = calculator.calculateCost(15000, 1200, "gemini-2.5-flash");
            // Phân tích:
            // input cost = 15000 * 0.075 / 1,000,000 = 0.001125
            // output cost = 1200 * 0.300 / 1,000,000 = 0.000360
            // total cost = 0.001125 + 0.000360 = 0.001485
            BigDecimal expected1 = new BigDecimal("0.00148500");
            
            if (cost1.compareTo(expected1) == 0) {
                System.out.println("  => [PASS] Cost is correct: " + calculator.formatCost(cost1));
                passed++;
            } else {
                System.out.println("  => [FAIL] Expected " + expected1 + " but got " + cost1);
            }
        } catch (Exception e) {
            System.out.println("  => [ERROR] " + e.getMessage());
        }

        System.out.println();

        // Test Case 2: input=250000, output=45000
        try {
            System.out.println("[Test Case 2] input=250000, output=45000");
            BigDecimal cost2 = calculator.calculateCost(250000, 45000, "gemini-2.5-flash");
            // Phân tích:
            // input cost = 250000 * 0.075 / 1,000,000 = 0.018750
            // output cost = 45000 * 0.300 / 1,000,000 = 0.013500
            // total cost = 0.018750 + 0.013500 = 0.032250
            BigDecimal expected2 = new BigDecimal("0.03225000");
            
            if (cost2.compareTo(expected2) == 0) {
                System.out.println("  => [PASS] Cost is correct: " + calculator.formatCost(cost2));
                passed++;
            } else {
                System.out.println("  => [FAIL] Expected " + expected2 + " but got " + cost2);
            }
        } catch (Exception e) {
            System.out.println("  => [ERROR] " + e.getMessage());
        }

        System.out.println("\n=================================================");
        System.out.println("Test Results: " + passed + "/" + total + " Passed (" + (passed * 100 / total) + "%)");
        System.out.println("=================================================");
    }
}
