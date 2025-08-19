package com.lynx.tasm.performance.performanceobserver;

import java.util.HashMap;

/* loaded from: classes46.dex */
public class InitLynxviewEntry extends PerformanceEntry {
    public double createLynxEnd;
    public double createLynxStart;

    public InitLynxviewEntry(HashMap<String, Object> map) {
        double dDoubleValue;
        super(map);
        if (map.get("createLynxStart") != null) {
            dDoubleValue = ((Double) map.get("createLynxStart")).doubleValue();
        } else {
            dDoubleValue = -1.0d;
        }
        this.createLynxStart = dDoubleValue;
        this.createLynxEnd = map.get("createLynxEnd") != null ? ((Double) map.get("createLynxEnd")).doubleValue() : -1.0d;
    }
}
