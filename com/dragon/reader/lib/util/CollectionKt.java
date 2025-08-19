package com.dragon.reader.lib.util;

import java.util.Iterator;
import java.util.Map;
import java.util.SortedMap;

/* loaded from: classes.dex */
public final class CollectionKt {
    public static final <K, V> V firstValue(SortedMap<K, V> sortedMap) {
        Iterator<Map.Entry<K, V>> it;
        Map.Entry<K, V> next;
        try {
            if (!(!sortedMap.isEmpty())) {
                sortedMap = null;
            }
            if (sortedMap == null || (it = sortedMap.entrySet().iterator()) == null || (next = it.next()) == null) {
                return null;
            }
            return next.getValue();
        } catch (Exception unused) {
            return null;
        }
    }
}
