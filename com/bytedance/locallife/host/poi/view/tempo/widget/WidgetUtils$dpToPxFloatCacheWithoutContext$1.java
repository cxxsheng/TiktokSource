package com.bytedance.locallife.host.poi.view.tempo.widget;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class WidgetUtils$dpToPxFloatCacheWithoutContext$1 extends LinkedHashMap<Float, Float> {
    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<Float, Float>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<Float, Float>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<Float> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Float> getValues() {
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
    public final /* bridge */ Collection<Float> values() {
        return getValues();
    }

    public WidgetUtils$dpToPxFloatCacheWithoutContext$1() {
        super(20, 0.75f, true);
    }

    public /* bridge */ boolean containsKey(Float f) {
        return super.containsKey((Object) f);
    }

    public /* bridge */ boolean containsValue(Float f) {
        return super.containsValue((Object) f);
    }

    public /* bridge */ Float get(Float f) {
        return (Float) super.get((Object) f);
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
        if (!(obj instanceof Float)) {
            return false;
        }
        return containsValue((Float) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof Float)) {
            return null;
        }
        return get((Float) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Float remove(Object obj) {
        if (!(obj instanceof Float)) {
            return null;
        }
        return remove((Float) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<Float, Float> entry) {
        if (size() > 20) {
            return true;
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Float get(Object obj) {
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

    public /* bridge */ Float remove(Float f) {
        return (Float) super.remove((Object) f);
    }

    public /* bridge */ Float getOrDefault(Float f, Float f2) {
        return (Float) super.getOrDefault((Object) f, f2);
    }

    public /* bridge */ boolean remove(Float f, Float f2) {
        return super.remove((Object) f, (Object) f2);
    }

    public final /* bridge */ Float getOrDefault(Object obj, Float f) {
        if (!(obj instanceof Float)) {
            return f;
        }
        return getOrDefault((Float) obj, f);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof Float)) {
            return obj2;
        }
        return getOrDefault((Float) obj, (Float) obj2);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof Float) || !(obj2 instanceof Float)) {
            return false;
        }
        return remove((Float) obj, (Float) obj2);
    }
}
