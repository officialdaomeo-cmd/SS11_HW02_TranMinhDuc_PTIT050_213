package com.rikkeipay.llm;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class LlmCostCalculator {
    // Bảng giá cho 1,000,000 tokens của mô hình gemini-2.5-flash
    private static final BigDecimal INPUT_COST_PER_MILLION = new BigDecimal("0.075");
    private static final BigDecimal OUTPUT_COST_PER_MILLION = new BigDecimal("0.300");
    private static final BigDecimal ONE_MILLION = new BigDecimal("1000000");

    /**
     * Tính toán chi phí LLM
     */
    public BigDecimal calculateCost(long inputTokens, long outputTokens, String model) {
        if (!"gemini-2.5-flash".equals(model)) {
            throw new IllegalArgumentException("Unsupported model: " + model);
        }

        BigDecimal inTokens = new BigDecimal(inputTokens);
        BigDecimal outTokens = new BigDecimal(outputTokens);

        // inputCost = (inTokens * 0.075) / 1,000,000
        BigDecimal inputCost = inTokens.multiply(INPUT_COST_PER_MILLION)
                .divide(ONE_MILLION, 10, RoundingMode.HALF_UP);

        // outputCost = (outTokens * 0.300) / 1,000,000
        BigDecimal outputCost = outTokens.multiply(OUTPUT_COST_PER_MILLION)
                .divide(ONE_MILLION, 10, RoundingMode.HALF_UP);

        // Tổng chi phí (chuẩn hóa về scale 8)
        return inputCost.add(outputCost).setScale(8, RoundingMode.HALF_UP);
    }

    /**
     * Format chi phí dạng $0.00000000 (phục vụ ghi log kiểm toán)
     */
    public String formatCost(BigDecimal cost) {
        if (cost == null) {
            return "$0.00000000";
        }
        return "$" + cost.setScale(8, RoundingMode.HALF_UP).toPlainString();
    }
}
