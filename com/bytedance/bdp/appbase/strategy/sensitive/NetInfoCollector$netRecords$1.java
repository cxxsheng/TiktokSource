package com.bytedance.bdp.appbase.strategy.sensitive;

import X.C475450Idw;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public final class NetInfoCollector$netRecords$1 extends LinkedHashMap<String, C475450Idw> {
    public NetInfoCollector$netRecords$1() {
        super(0, 0.75f, false);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, C475450Idw>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, C475450Idw>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<C475450Idw> getValues() {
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
    public final /* bridge */ Collection<C475450Idw> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(C475450Idw c475450Idw) {
        return super.containsValue((Object) c475450Idw);
    }

    public /* bridge */ C475450Idw get(String str) {
        return (C475450Idw) super.get((Object) str);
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
        if (!(obj instanceof C475450Idw)) {
            return false;
        }
        return containsValue((C475450Idw) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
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

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, C475450Idw> entry) {
        if (size() > 3) {
            return true;
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C475450Idw get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C475450Idw remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public /* bridge */ C475450Idw remove(String str) {
        return (C475450Idw) super.remove((Object) str);
    }

    public /* bridge */ C475450Idw getOrDefault(String str, C475450Idw c475450Idw) {
        return (C475450Idw) super.getOrDefault((Object) str, (String) c475450Idw);
    }

    public /* bridge */ boolean remove(String str, C475450Idw c475450Idw) {
        return super.remove((Object) str, (Object) c475450Idw);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (C475450Idw) obj2);
    }

    public final /* bridge */ C475450Idw getOrDefault(Object obj, C475450Idw c475450Idw) {
        if (!(obj instanceof String)) {
            return c475450Idw;
        }
        return getOrDefault((String) obj, c475450Idw);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof C475450Idw)) {
            return false;
        }
        return remove((String) obj, (C475450Idw) obj2);
    }
}
