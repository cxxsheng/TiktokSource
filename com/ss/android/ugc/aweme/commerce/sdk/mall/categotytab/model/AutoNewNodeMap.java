package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.model;

import X.C593050N7s;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class AutoNewNodeMap extends LinkedHashMap<String, C593050N7s> {
    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, C593050N7s>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, C593050N7s>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<C593050N7s> getValues() {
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
    public final /* bridge */ Collection<C593050N7s> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(C593050N7s c593050N7s) {
        return super.containsValue((Object) c593050N7s);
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
        if (!(obj instanceof C593050N7s)) {
            return false;
        }
        return containsValue((C593050N7s) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    public /* bridge */ C593050N7s remove(String str) {
        return (C593050N7s) super.remove((Object) str);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C593050N7s get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C593050N7s remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public C593050N7s get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C593050N7s c593050N7s = (C593050N7s) super.get((Object) key);
        if (c593050N7s == null) {
            C593050N7s c593050N7s2 = new C593050N7s();
            put(key, c593050N7s2);
            return c593050N7s2;
        }
        return c593050N7s;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public /* bridge */ C593050N7s getOrDefault(String str, C593050N7s c593050N7s) {
        return (C593050N7s) super.getOrDefault((Object) str, (String) c593050N7s);
    }

    public /* bridge */ boolean remove(String str, C593050N7s c593050N7s) {
        return super.remove((Object) str, (Object) c593050N7s);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (C593050N7s) obj2);
    }

    public final /* bridge */ C593050N7s getOrDefault(Object obj, C593050N7s c593050N7s) {
        if (!(obj instanceof String)) {
            return c593050N7s;
        }
        return getOrDefault((String) obj, c593050N7s);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof C593050N7s)) {
            return false;
        }
        return remove((String) obj, (C593050N7s) obj2);
    }
}
