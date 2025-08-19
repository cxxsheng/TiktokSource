package com.ss.android.ugc.aweme.feed.wormhole;

import X.C904870ZVa;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class PlayCachePreview$Companion$cacheSeiMap$1 extends LinkedHashMap<String, C904870ZVa> {
    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, C904870ZVa>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, C904870ZVa>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<C904870ZVa> getValues() {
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
    public final /* bridge */ Collection<C904870ZVa> values() {
        return getValues();
    }

    public PlayCachePreview$Companion$cacheSeiMap$1() {
        super(10, 0.75f, true);
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(C904870ZVa c904870ZVa) {
        return super.containsValue((Object) c904870ZVa);
    }

    public /* bridge */ C904870ZVa get(String str) {
        return (C904870ZVa) super.get((Object) str);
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
        if (!(obj instanceof C904870ZVa)) {
            return false;
        }
        return containsValue((C904870ZVa) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C904870ZVa get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C904870ZVa remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, C904870ZVa> entry) {
        if (size() > 15) {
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

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public /* bridge */ C904870ZVa remove(String str) {
        return (C904870ZVa) super.remove((Object) str);
    }

    public /* bridge */ C904870ZVa getOrDefault(String str, C904870ZVa c904870ZVa) {
        return (C904870ZVa) super.getOrDefault((Object) str, (String) c904870ZVa);
    }

    public /* bridge */ boolean remove(String str, C904870ZVa c904870ZVa) {
        return super.remove((Object) str, (Object) c904870ZVa);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (C904870ZVa) obj2);
    }

    public final /* bridge */ C904870ZVa getOrDefault(Object obj, C904870ZVa c904870ZVa) {
        if (!(obj instanceof String)) {
            return c904870ZVa;
        }
        return getOrDefault((String) obj, c904870ZVa);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof C904870ZVa)) {
            return false;
        }
        return remove((String) obj, (C904870ZVa) obj2);
    }
}
