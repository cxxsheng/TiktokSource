package com.lynx.tasm.performance.performanceobserver;

import java.util.HashMap;

/* loaded from: classes46.dex */
public class MetricActualFmpEntry extends PerformanceEntry {
    public PerformanceMetric actualFmp;
    public PerformanceMetric lynxActualFmp;
    public PerformanceMetric totalActualFmp;

    public MetricActualFmpEntry(HashMap<String, Object> map) {
        PerformanceMetric performanceMetric;
        PerformanceMetric performanceMetric2;
        PerformanceMetric performanceMetric3;
        super(map);
        if (map.get("actualFmp") != null) {
            performanceMetric = new PerformanceMetric((HashMap) map.get("actualFmp"));
        } else {
            performanceMetric = new PerformanceMetric(new HashMap());
        }
        this.actualFmp = performanceMetric;
        if (map.get("lynxActualFmp") != null) {
            performanceMetric2 = new PerformanceMetric((HashMap) map.get("lynxActualFmp"));
        } else {
            performanceMetric2 = new PerformanceMetric(new HashMap());
        }
        this.lynxActualFmp = performanceMetric2;
        if (map.get("totalActualFmp") != null) {
            performanceMetric3 = new PerformanceMetric((HashMap) map.get("totalActualFmp"));
        } else {
            performanceMetric3 = new PerformanceMetric(new HashMap());
        }
        this.totalActualFmp = performanceMetric3;
    }
}
