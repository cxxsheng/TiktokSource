package com.lynx.tasm.performance.performanceobserver;

import java.util.HashMap;

/* loaded from: classes46.dex */
public class MetricFcpEntry extends PerformanceEntry {
    public PerformanceMetric fcp;
    public PerformanceMetric lynxFcp;
    public PerformanceMetric totalFcp;

    public MetricFcpEntry(HashMap<String, Object> map) {
        PerformanceMetric performanceMetric;
        PerformanceMetric performanceMetric2;
        PerformanceMetric performanceMetric3;
        super(map);
        if (map.get("fcp") != null) {
            performanceMetric = new PerformanceMetric((HashMap) map.get("fcp"));
        } else {
            performanceMetric = new PerformanceMetric(new HashMap());
        }
        this.fcp = performanceMetric;
        if (map.get("lynxFcp") != null) {
            performanceMetric2 = new PerformanceMetric((HashMap) map.get("lynxFcp"));
        } else {
            performanceMetric2 = new PerformanceMetric(new HashMap());
        }
        this.lynxFcp = performanceMetric2;
        if (map.get("totalFcp") != null) {
            performanceMetric3 = new PerformanceMetric((HashMap) map.get("totalFcp"));
        } else {
            performanceMetric3 = new PerformanceMetric(new HashMap());
        }
        this.totalFcp = performanceMetric3;
    }
}
