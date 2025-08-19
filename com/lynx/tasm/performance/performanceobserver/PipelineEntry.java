package com.lynx.tasm.performance.performanceobserver;

import java.util.HashMap;

/* loaded from: classes46.dex */
public class PipelineEntry extends PerformanceEntry {
    public HashMap<String, Object> frameworkRenderingTiming;
    public String identifier;
    public double layoutEnd;
    public double layoutStart;
    public double layoutUiOperationExecuteEnd;
    public double layoutUiOperationExecuteStart;
    public double mtsRenderEnd;
    public double mtsRenderStart;
    public double paintEnd;
    public double paintingUiOperationExecuteEnd;
    public double paintingUiOperationExecuteStart;
    public double pipelineEnd;
    public double pipelineStart;
    public double resolveEnd;
    public double resolveStart;

    public PipelineEntry(HashMap<String, Object> map) {
        String str;
        double dDoubleValue;
        double dDoubleValue2;
        double dDoubleValue3;
        double dDoubleValue4;
        double dDoubleValue5;
        double dDoubleValue6;
        double dDoubleValue7;
        double dDoubleValue8;
        double dDoubleValue9;
        double dDoubleValue10;
        double dDoubleValue11;
        double dDoubleValue12;
        HashMap<String, Object> map2;
        super(map);
        if (map.get("identifier") != null) {
            str = (String) map.get("identifier");
        } else {
            str = "";
        }
        this.identifier = str;
        if (map.get("pipelineStart") != null) {
            dDoubleValue = ((Double) map.get("pipelineStart")).doubleValue();
        } else {
            dDoubleValue = -1.0d;
        }
        this.pipelineStart = dDoubleValue;
        if (map.get("pipelineEnd") != null) {
            dDoubleValue2 = ((Double) map.get("pipelineEnd")).doubleValue();
        } else {
            dDoubleValue2 = -1.0d;
        }
        this.pipelineEnd = dDoubleValue2;
        if (map.get("mtsRenderStart") != null) {
            dDoubleValue3 = ((Double) map.get("mtsRenderStart")).doubleValue();
        } else {
            dDoubleValue3 = -1.0d;
        }
        this.mtsRenderStart = dDoubleValue3;
        if (map.get("mtsRenderEnd") != null) {
            dDoubleValue4 = ((Double) map.get("mtsRenderEnd")).doubleValue();
        } else {
            dDoubleValue4 = -1.0d;
        }
        this.mtsRenderEnd = dDoubleValue4;
        if (map.get("resolveStart") != null) {
            dDoubleValue5 = ((Double) map.get("resolveStart")).doubleValue();
        } else {
            dDoubleValue5 = -1.0d;
        }
        this.resolveStart = dDoubleValue5;
        if (map.get("resolveEnd") != null) {
            dDoubleValue6 = ((Double) map.get("resolveEnd")).doubleValue();
        } else {
            dDoubleValue6 = -1.0d;
        }
        this.resolveEnd = dDoubleValue6;
        if (map.get("layoutStart") != null) {
            dDoubleValue7 = ((Double) map.get("layoutStart")).doubleValue();
        } else {
            dDoubleValue7 = -1.0d;
        }
        this.layoutStart = dDoubleValue7;
        if (map.get("layoutEnd") != null) {
            dDoubleValue8 = ((Double) map.get("layoutEnd")).doubleValue();
        } else {
            dDoubleValue8 = -1.0d;
        }
        this.layoutEnd = dDoubleValue8;
        if (map.get("paintingUiOperationExecuteStart") != null) {
            dDoubleValue9 = ((Double) map.get("paintingUiOperationExecuteStart")).doubleValue();
        } else {
            dDoubleValue9 = -1.0d;
        }
        this.paintingUiOperationExecuteStart = dDoubleValue9;
        if (map.get("paintingUiOperationExecuteEnd") != null) {
            dDoubleValue10 = ((Double) map.get("paintingUiOperationExecuteEnd")).doubleValue();
        } else {
            dDoubleValue10 = -1.0d;
        }
        this.paintingUiOperationExecuteEnd = dDoubleValue10;
        if (map.get("layoutUiOperationExecuteStart") != null) {
            dDoubleValue11 = ((Double) map.get("layoutUiOperationExecuteStart")).doubleValue();
        } else {
            dDoubleValue11 = -1.0d;
        }
        this.layoutUiOperationExecuteStart = dDoubleValue11;
        if (map.get("layoutUiOperationExecuteEnd") != null) {
            dDoubleValue12 = ((Double) map.get("layoutUiOperationExecuteEnd")).doubleValue();
        } else {
            dDoubleValue12 = -1.0d;
        }
        this.layoutUiOperationExecuteEnd = dDoubleValue12;
        this.paintEnd = map.get("paintEnd") != null ? ((Double) map.get("paintEnd")).doubleValue() : -1.0d;
        if (map.get("frameworkRenderingTiming") != null) {
            map2 = (HashMap) map.get("frameworkRenderingTiming");
        } else {
            map2 = new HashMap<>();
        }
        this.frameworkRenderingTiming = map2;
    }
}
