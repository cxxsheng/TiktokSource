package com.bytedance.locallife.host.poi.view.tempo.widget;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class WidgetUtils$pxToDpFloatCacheWithoutContext$1 extends LinkedHashMap<Float, Integer> {
    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<Float, Integer>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<Float, Integer>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<Float> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Integer> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Float> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<Integer> values() {
        return getValues();
    }

    public WidgetUtils$pxToDpFloatCacheWithoutContext$1() {
        super(20, 0.75f, true);
    }

    public /* bridge */ boolean containsKey(Float f) {
        return super.containsKey((Object) f);
    }

    public /* bridge */ boolean containsValue(Integer num) {
        return super.containsValue((Object) num);
    }

    public /* bridge */ Integer get(Float f) {
        return (Integer) super.get((Object) f);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof Float)) {
            return false;
        }
        return containsKey((Float) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        return containsValue((Integer) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Integer get(Object obj) {
        if (!(obj instanceof Float)) {
            return null;
        }
        return get((Float) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Integer remove(Object obj) {
        if (!(obj instanceof Float)) {
            return null;
        }
        return remove((Float) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<Float, Integer> entry) {
        if (size() > 20) {
            return true;
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof Float)) {
            return null;
        }
        return get((Float) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof Float)) {
            return null;
        }
        return remove((Float) obj);
    }

    public /* bridge */ Integer remove(Float f) {
        return (Integer) super.remove((Object) f);
    }

    public /* bridge */ Integer getOrDefault(Float f, Integer num) {
        return (Integer) super.getOrDefault((Object) f, (Float) num);
    }

    public /* bridge */ boolean remove(Float f, Integer num) {
        return super.remove((Object) f, (Object) num);
    }

    public final /* bridge */ Integer getOrDefault(Object obj, Integer num) {
        if (!(obj instanceof Float)) {
            return num;
        }
        return getOrDefault((Float) obj, num);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof Float)) {
            return obj2;
        }
        return getOrDefault((Float) obj, (Integer) obj2);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof Float) || !(obj2 instanceof Integer)) {
            return false;
        }
        return remove((Float) obj, (Integer) obj2);
    }
}
