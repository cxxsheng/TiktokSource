package com.bytedance.android.livesdk.player.game;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class MultiRenderSeiFrame$Companion$frameFifoCache$2$1 extends LinkedHashMap<Integer, MultiRenderSeiFrame> {
    public MultiRenderSeiFrame$Companion$frameFifoCache$2$1() {
        super(5, 0.75f, true);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<Integer, MultiRenderSeiFrame>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<Integer, MultiRenderSeiFrame>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<Integer> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<MultiRenderSeiFrame> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Integer> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<MultiRenderSeiFrame> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(Integer num) {
        return super.containsKey((Object) num);
    }

    public /* bridge */ boolean containsValue(MultiRenderSeiFrame multiRenderSeiFrame) {
        return super.containsValue((Object) multiRenderSeiFrame);
    }

    public /* bridge */ MultiRenderSeiFrame get(Integer num) {
        return (MultiRenderSeiFrame) super.get((Object) num);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        return containsKey((Integer) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof MultiRenderSeiFrame)) {
            return false;
        }
        return containsValue((MultiRenderSeiFrame) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ MultiRenderSeiFrame get(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        return get((Integer) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        return remove((Integer) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<Integer, MultiRenderSeiFrame> entry) {
        if (size() > 5) {
            return true;
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        return get((Integer) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ MultiRenderSeiFrame remove(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        return remove((Integer) obj);
    }

    public /* bridge */ MultiRenderSeiFrame remove(Integer num) {
        return (MultiRenderSeiFrame) super.remove((Object) num);
    }

    public /* bridge */ MultiRenderSeiFrame getOrDefault(Integer num, MultiRenderSeiFrame multiRenderSeiFrame) {
        return (MultiRenderSeiFrame) super.getOrDefault((Object) num, (Integer) multiRenderSeiFrame);
    }

    public /* bridge */ boolean remove(Integer num, MultiRenderSeiFrame multiRenderSeiFrame) {
        return super.remove((Object) num, (Object) multiRenderSeiFrame);
    }

    public final /* bridge */ MultiRenderSeiFrame getOrDefault(Object obj, MultiRenderSeiFrame multiRenderSeiFrame) {
        if (!(obj instanceof Integer)) {
            return multiRenderSeiFrame;
        }
        return getOrDefault((Integer) obj, multiRenderSeiFrame);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof Integer)) {
            return obj2;
        }
        return getOrDefault((Integer) obj, (MultiRenderSeiFrame) obj2);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof Integer) || !(obj2 instanceof MultiRenderSeiFrame)) {
            return false;
        }
        return remove((Integer) obj, (MultiRenderSeiFrame) obj2);
    }
}
