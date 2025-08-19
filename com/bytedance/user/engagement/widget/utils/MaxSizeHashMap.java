package com.bytedance.user.engagement.widget.utils;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class MaxSizeHashMap<K, V> extends LinkedHashMap<K, V> {
    public final int maxSize;

    public MaxSizeHashMap(int i) {
        this.maxSize = i;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, V> entry) {
        if (size() > this.maxSize) {
            return true;
        }
        return false;
    }
}
