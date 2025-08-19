package com.lynx.tasm.performance.performanceobserver;

import com.lynx.react.bridge.ReadableMap;
import java.util.HashMap;

/* loaded from: classes46.dex */
public class PerformanceEntryConverter {
    public static PerformanceEntry makePerformanceEntry(ReadableMap readableMap) {
        HashMap<String, Object> mapAsHashMap = readableMap.asHashMap();
        String str = (String) mapAsHashMap.get("name");
        String str2 = (String) mapAsHashMap.get("entryType");
        if (str2.equals("pipeline") && str.equals("updateTriggeredByBts")) {
            return new PipelineEntry(readableMap.asHashMap());
        }
        if (str2.equals("pipeline") && str.equals("updateTriggeredByNative")) {
            return new PipelineEntry(readableMap.asHashMap());
        }
        if (str2.equals("pipeline") && str.equals("reactLynxHydrate")) {
            return new PipelineEntry(readableMap.asHashMap());
        }
        if (str2.equals("pipeline") && str.equals("setNativeProps")) {
            return new PipelineEntry(readableMap.asHashMap());
        }
        if (str2.equals("pipeline") && str.equals("updateGlobalProps")) {
            return new PipelineEntry(readableMap.asHashMap());
        }
        if (str2.equals("pipeline") && str.equals("loadBundle")) {
            return new LoadBundleEntry(readableMap.asHashMap());
        }
        if (str2.equals("pipeline") && str.equals("reloadBundleFromNative")) {
            return new LoadBundleEntry(readableMap.asHashMap());
        }
        if (str2.equals("pipeline") && str.equals("reloadBundleFromBts")) {
            return new LoadBundleEntry(readableMap.asHashMap());
        }
        if (str2.equals("init") && str.equals("container")) {
            return new InitContainerEntry(readableMap.asHashMap());
        }
        if (str2.equals("init") && str.equals("lynxview")) {
            return new InitLynxviewEntry(readableMap.asHashMap());
        }
        if (str2.equals("init") && str.equals("backgroundRuntime")) {
            return new InitBackgroundRuntimeEntry(readableMap.asHashMap());
        }
        if (str2.equals("metric") && str.equals("fcp")) {
            return new MetricFcpEntry(readableMap.asHashMap());
        }
        if (str2.equals("metric") && str.equals("actualFmp")) {
            return new MetricActualFmpEntry(readableMap.asHashMap());
        }
        return new PerformanceEntry(readableMap.asHashMap());
    }
}
