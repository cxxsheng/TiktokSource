package com.ss.android.ugc.aweme.modules.relatedList.ez;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes36.dex */
public final class RelatedVideoListLRUMap<KEY, VALUE> extends LinkedHashMap<KEY, VALUE> {
    public final int capacity;

    public RelatedVideoListLRUMap() {
        this(16);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<KEY, VALUE>> entrySet() {
        return (Set<Map.Entry<KEY, VALUE>>) getEntries();
    }

    public /* bridge */ Set<Map.Entry<Object, Object>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<Object> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Object> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<KEY> keySet() {
        return (Set<KEY>) getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<VALUE> values() {
        return (Collection<VALUE>) getValues();
    }

    public RelatedVideoListLRUMap(int i) {
        super(i, 0.75f, true);
        this.capacity = i;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<KEY, VALUE> entry) {
        if (size() > this.capacity) {
            return true;
        }
        return false;
    }
}
