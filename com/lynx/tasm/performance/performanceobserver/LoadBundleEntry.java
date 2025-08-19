package com.lynx.tasm.performance.performanceobserver;

import java.util.HashMap;

/* loaded from: classes46.dex */
public class LoadBundleEntry extends PipelineEntry {
    public double ffiEnd;
    public double ffiStart;
    public double loadBackgroundEnd;
    public double loadBackgroundStart;
    public double loadBundleEnd;
    public double loadBundleStart;
    public double parseEnd;
    public double parseStart;
    public double verifyTasmEnd;
    public double verifyTasmStart;

    public LoadBundleEntry(HashMap<String, Object> map) {
        double dDoubleValue;
        double dDoubleValue2;
        double dDoubleValue3;
        double dDoubleValue4;
        double dDoubleValue5;
        double dDoubleValue6;
        double dDoubleValue7;
        double dDoubleValue8;
        double dDoubleValue9;
        super(map);
        if (map.get("loadBundleStart") != null) {
            dDoubleValue = ((Double) map.get("loadBundleStart")).doubleValue();
        } else {
            dDoubleValue = -1.0d;
        }
        this.loadBundleStart = dDoubleValue;
        if (map.get("loadBundleEnd") != null) {
            dDoubleValue2 = ((Double) map.get("loadBundleEnd")).doubleValue();
        } else {
            dDoubleValue2 = -1.0d;
        }
        this.loadBundleEnd = dDoubleValue2;
        if (map.get("parseStart") != null) {
            dDoubleValue3 = ((Double) map.get("parseStart")).doubleValue();
        } else {
            dDoubleValue3 = -1.0d;
        }
        this.parseStart = dDoubleValue3;
        if (map.get("parseEnd") != null) {
            dDoubleValue4 = ((Double) map.get("parseEnd")).doubleValue();
        } else {
            dDoubleValue4 = -1.0d;
        }
        this.parseEnd = dDoubleValue4;
        if (map.get("loadBackgroundStart") != null) {
            dDoubleValue5 = ((Double) map.get("loadBackgroundStart")).doubleValue();
        } else {
            dDoubleValue5 = -1.0d;
        }
        this.loadBackgroundStart = dDoubleValue5;
        if (map.get("loadBackgroundEnd") != null) {
            dDoubleValue6 = ((Double) map.get("loadBackgroundEnd")).doubleValue();
        } else {
            dDoubleValue6 = -1.0d;
        }
        this.loadBackgroundEnd = dDoubleValue6;
        if (map.get("verifyTasmStart") != null) {
            dDoubleValue7 = ((Double) map.get("verifyTasmStart")).doubleValue();
        } else {
            dDoubleValue7 = -1.0d;
        }
        this.verifyTasmStart = dDoubleValue7;
        if (map.get("verifyTasmEnd") != null) {
            dDoubleValue8 = ((Double) map.get("verifyTasmEnd")).doubleValue();
        } else {
            dDoubleValue8 = -1.0d;
        }
        this.verifyTasmEnd = dDoubleValue8;
        if (map.get("ffiStart") != null) {
            dDoubleValue9 = ((Double) map.get("ffiStart")).doubleValue();
        } else {
            dDoubleValue9 = -1.0d;
        }
        this.ffiStart = dDoubleValue9;
        this.ffiEnd = map.get("ffiEnd") != null ? ((Double) map.get("ffiEnd")).doubleValue() : -1.0d;
    }
}
