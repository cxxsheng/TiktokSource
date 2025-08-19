package com.lynx.tasm.performance.performanceobserver;

import java.util.HashMap;

/* loaded from: classes46.dex */
public class InitContainerEntry extends PerformanceEntry {
    public double containerInitEnd;
    public double containerInitStart;
    public HashMap<String, Double> extraTiming;
    public double openTime;
    public double prepareTemplateEnd;
    public double prepareTemplateStart;

    public InitContainerEntry(HashMap<String, Object> map) {
        double dDoubleValue;
        double dDoubleValue2;
        double dDoubleValue3;
        double dDoubleValue4;
        HashMap<String, Double> map2;
        super(map);
        if (map.get("openTime") != null) {
            dDoubleValue = ((Double) map.get("openTime")).doubleValue();
        } else {
            dDoubleValue = -1.0d;
        }
        this.openTime = dDoubleValue;
        if (map.get("containerInitStart") != null) {
            dDoubleValue2 = ((Double) map.get("containerInitStart")).doubleValue();
        } else {
            dDoubleValue2 = -1.0d;
        }
        this.containerInitStart = dDoubleValue2;
        if (map.get("containerInitEnd") != null) {
            dDoubleValue3 = ((Double) map.get("containerInitEnd")).doubleValue();
        } else {
            dDoubleValue3 = -1.0d;
        }
        this.containerInitEnd = dDoubleValue3;
        if (map.get("prepareTemplateStart") != null) {
            dDoubleValue4 = ((Double) map.get("prepareTemplateStart")).doubleValue();
        } else {
            dDoubleValue4 = -1.0d;
        }
        this.prepareTemplateStart = dDoubleValue4;
        this.prepareTemplateEnd = map.get("prepareTemplateEnd") != null ? ((Double) map.get("prepareTemplateEnd")).doubleValue() : -1.0d;
        if (map.get("extraTiming") != null) {
            map2 = (HashMap) map.get("extraTiming");
        } else {
            map2 = new HashMap<>();
        }
        this.extraTiming = map2;
    }
}
