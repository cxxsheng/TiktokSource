package com.bytedance.ies.bullet.prefetchv2;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class PrefetchRequestKt {
    public static final Map<String, String> toStringMap(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
        }
        return linkedHashMap;
    }
}
