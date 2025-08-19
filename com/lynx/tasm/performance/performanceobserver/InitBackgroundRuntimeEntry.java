package com.lynx.tasm.performance.performanceobserver;

import java.util.HashMap;

/* loaded from: classes46.dex */
public class InitBackgroundRuntimeEntry extends PerformanceEntry {
    public double loadCoreEnd;
    public double loadCoreStart;

    public InitBackgroundRuntimeEntry(HashMap<String, Object> map) {
        double dDoubleValue;
        super(map);
        if (map.get("loadCoreStart") != null) {
            dDoubleValue = ((Double) map.get("loadCoreStart")).doubleValue();
        } else {
            dDoubleValue = -1.0d;
        }
        this.loadCoreStart = dDoubleValue;
        this.loadCoreEnd = map.get("loadCoreEnd") != null ? ((Double) map.get("loadCoreEnd")).doubleValue() : -1.0d;
    }
}
