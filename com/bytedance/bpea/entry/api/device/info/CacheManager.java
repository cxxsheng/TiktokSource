package com.bytedance.bpea.entry.api.device.info;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class CacheManager {
    public static final CacheManager INSTANCE = new CacheManager();
    public static final Map<String, Object> cacheMap = new LinkedHashMap();

    public final <T> T getCache(String str) {
        return (T) cacheMap.get(str);
    }

    public final void saveCache(String str, Object obj) {
        cacheMap.put(str, obj);
    }
}
