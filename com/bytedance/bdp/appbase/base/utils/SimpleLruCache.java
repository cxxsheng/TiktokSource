package com.bytedance.bdp.appbase.base.utils;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SimpleLruCache<K, V> {
    public final int LIZ;
    public final LinkedHashMap<K, V> LIZIZ;

    public final V LIZ(K k) {
        V vRemove;
        synchronized (this) {
            vRemove = this.LIZIZ.remove(k);
        }
        return vRemove;
    }

    public final V get(K k) {
        V v;
        synchronized (this) {
            v = this.LIZIZ.get(k);
        }
        return v;
    }

    public final void forEach(Function1<? super Map.Entry<? extends K, ? extends V>, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        synchronized (this) {
            Iterator<Map.Entry<K, V>> it = this.LIZIZ.entrySet().iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
        }
    }

    public SimpleLruCache(int i, boolean z) {
        this.LIZ = i;
        if (i > 0) {
            this.LIZIZ = new LinkedHashMap<>(0, 0.75f, z);
        } else {
            "maxSize <= 0".toString();
            throw new IllegalArgumentException("maxSize <= 0");
        }
    }

    public final V getOrPut(K k, Function0<? extends V> defaultValue) {
        V vInvoke;
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        synchronized (this) {
            vInvoke = get(k);
            if (vInvoke == null) {
                vInvoke = defaultValue.invoke();
                put(k, vInvoke);
            }
        }
        return vInvoke;
    }

    public final void put(K k, V v) {
        synchronized (this) {
            if (this.LIZIZ.size() >= this.LIZ) {
                LinkedHashMap<K, V> linkedHashMap = this.LIZIZ;
                Set<Map.Entry<K, V>> setEntrySet = linkedHashMap.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "cacheMap.entries");
                linkedHashMap.remove(((Map.Entry) CollectionsKt___CollectionsKt.first(setEntrySet)).getKey());
            }
            this.LIZIZ.put(k, v);
        }
    }
}
