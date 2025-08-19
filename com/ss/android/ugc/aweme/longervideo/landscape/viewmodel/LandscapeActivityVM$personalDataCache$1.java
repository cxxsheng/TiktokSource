package com.ss.android.ugc.aweme.longervideo.landscape.viewmodel;

import X.C2381309Eq;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class LandscapeActivityVM$personalDataCache$1 extends LinkedHashMap<String, C2381309Eq> {
    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, C2381309Eq>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, C2381309Eq>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<C2381309Eq> getValues() {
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
    public final /* bridge */ Collection<C2381309Eq> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(C2381309Eq c2381309Eq) {
        return super.containsValue((Object) c2381309Eq);
    }

    public /* bridge */ C2381309Eq get(String str) {
        return (C2381309Eq) super.get((Object) str);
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
        if (!(obj instanceof C2381309Eq)) {
            return false;
        }
        return containsValue((C2381309Eq) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C2381309Eq remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, C2381309Eq> entry) {
        if (size() > 3) {
            return true;
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C2381309Eq get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public /* bridge */ C2381309Eq remove(String str) {
        return (C2381309Eq) super.remove((Object) str);
    }

    public /* bridge */ C2381309Eq getOrDefault(String str, C2381309Eq c2381309Eq) {
        return (C2381309Eq) super.getOrDefault((Object) str, (String) c2381309Eq);
    }

    public /* bridge */ boolean remove(String str, C2381309Eq c2381309Eq) {
        return super.remove((Object) str, (Object) c2381309Eq);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (C2381309Eq) obj2);
    }

    public final /* bridge */ C2381309Eq getOrDefault(Object obj, C2381309Eq c2381309Eq) {
        if (!(obj instanceof String)) {
            return c2381309Eq;
        }
        return getOrDefault((String) obj, c2381309Eq);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof C2381309Eq)) {
            return false;
        }
        return remove((String) obj, (C2381309Eq) obj2);
    }
}
