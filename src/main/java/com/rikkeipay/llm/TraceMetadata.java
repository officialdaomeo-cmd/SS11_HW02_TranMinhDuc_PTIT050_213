package com.rikkeipay.llm;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public record TraceMetadata(
        String department,
        String environment,
        String userId,
        String sessionId,
        String model,
        BigDecimal estimatedCost
) {
    /**
     * Chuyển đổi TraceMetadata sang Map để nhúng vào metadata của Trace trên Langfuse
     */
    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("department", department);
        map.put("environment", environment);
        map.put("userId", userId);
        map.put("sessionId", sessionId);
        map.put("model", model);
        map.put("estimatedCost", estimatedCost != null ? estimatedCost.toPlainString() : "0");
        return map;
    }

    /**
     * Chuyển đổi TraceMetadata sang JSON String để truyền tải hoặc logging
     */
    public String toJsonString() {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"department\": \"").append(department != null ? department : "").append("\",\n");
        json.append("  \"environment\": \"").append(environment != null ? environment : "").append("\",\n");
        json.append("  \"userId\": \"").append(userId != null ? userId : "").append("\",\n");
        json.append("  \"sessionId\": \"").append(sessionId != null ? sessionId : "").append("\",\n");
        json.append("  \"model\": \"").append(model != null ? model : "").append("\",\n");
        json.append("  \"estimatedCost\": ").append(estimatedCost != null ? estimatedCost.toPlainString() : "0").append("\n");
        json.append("}");
        return json.toString();
    }
}
