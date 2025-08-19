package com.lynx.tasm.performance.performanceobserver;

import java.util.HashMap;

/* loaded from: classes26.dex */
public class PerformanceEntry {
    public String entryType;
    public String name;
    public HashMap<String, Object> rawMap;

    public HashMap<String, Object> toHashMap() {
        return this.rawMap;
    }

    public PerformanceEntry(HashMap<String, Object> map) {
        String str;
        if (map.get("name") == null) {
            str = "";
        } else {
            str = (String) map.get("name");
        }
        this.name = str;
        this.entryType = map.get("entryType") != null ? (String) map.get("entryType") : "";
        this.rawMap = map;
    }
}
