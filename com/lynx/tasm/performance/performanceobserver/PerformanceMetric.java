package com.lynx.tasm.performance.performanceobserver;

import java.util.HashMap;

/* loaded from: classes45.dex */
public class PerformanceMetric {
    public double duration;
    public double endTimestamp;
    public String endTimestampName;
    public String name;
    public double startTimestamp;
    public String startTimestampName;

    public PerformanceMetric(HashMap<String, Object> map) {
        String str;
        double dDoubleValue;
        String str2;
        double dDoubleValue2;
        if (map.get("name") == null) {
            str = "";
        } else {
            str = (String) map.get("name");
        }
        this.name = str;
        if (map.get("duration") != null) {
            dDoubleValue = ((Double) map.get("duration")).doubleValue();
        } else {
            dDoubleValue = -1.0d;
        }
        this.duration = dDoubleValue;
        if (map.get("startTimestampName") == null) {
            str2 = "";
        } else {
            str2 = (String) map.get("startTimestampName");
        }
        this.startTimestampName = str2;
        if (map.get("startTimestamp") != null) {
            dDoubleValue2 = ((Double) map.get("startTimestamp")).doubleValue();
        } else {
            dDoubleValue2 = -1.0d;
        }
        this.startTimestamp = dDoubleValue2;
        this.endTimestampName = map.get("endTimestampName") != null ? (String) map.get("endTimestampName") : "";
        this.endTimestamp = map.get("endTimestamp") != null ? ((Double) map.get("endTimestamp")).doubleValue() : -1.0d;
    }
}
