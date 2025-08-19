package com.ss.android.ugc.aweme.dpf;

import X.C1277850jFU;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ThreadPriorityManager$threadAdjustLog$1 extends LinkedHashMap<String, C1277850jFU> {
    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, C1277850jFU>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, C1277850jFU>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<C1277850jFU> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<C1277850jFU> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(C1277850jFU c1277850jFU) {
        return super.containsValue((Object) c1277850jFU);
    }

    public /* bridge */ C1277850jFU get(String str) {
        return (C1277850jFU) super.get((Object) str);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof C1277850jFU)) {
            return false;
        }
        return containsValue((C1277850jFU) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C1277850jFU get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C1277850jFU remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, C1277850jFU> entry) {
        if (size() > 50) {
            return true;
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    public C1277850jFU remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C1277850jFU c1277850jFU = (C1277850jFU) super.remove((Object) key);
        if (c1277850jFU != null) {
            ThreadPriorityManager.LIZIZ.release(c1277850jFU);
        }
        return c1277850jFU;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public /* bridge */ C1277850jFU getOrDefault(String str, C1277850jFU c1277850jFU) {
        return (C1277850jFU) super.getOrDefault((Object) str, (String) c1277850jFU);
    }

    public /* bridge */ boolean remove(String str, C1277850jFU c1277850jFU) {
        return super.remove((Object) str, (Object) c1277850jFU);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (C1277850jFU) obj2);
    }

    public final /* bridge */ C1277850jFU getOrDefault(Object obj, C1277850jFU c1277850jFU) {
        if (!(obj instanceof String)) {
            return c1277850jFU;
        }
        return getOrDefault((String) obj, c1277850jFU);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof C1277850jFU)) {
            return false;
        }
        return remove((String) obj, (C1277850jFU) obj2);
    }
}
