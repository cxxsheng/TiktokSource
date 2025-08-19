package com.bytedance.pia.core.misc;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class LRUCache<K, V> extends LinkedHashMap<K, V> {
    public final int cacheSize;

    public LRUCache(int i) {
        super(i, 1.0f, true);
        this.cacheSize = i;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry entry) {
        if (size() > this.cacheSize) {
            return true;
        }
        return false;
    }
}
