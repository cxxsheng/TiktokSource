package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo;

import X.C1091220eOT;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes14.dex */
public final class LPPConfigTipsRepo$tipsMap$1 extends LinkedHashMap<String, C1091220eOT> {
    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, C1091220eOT>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, C1091220eOT>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<C1091220eOT> getValues() {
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
    public final /* bridge */ Collection<C1091220eOT> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(C1091220eOT c1091220eOT) {
        return super.containsValue((Object) c1091220eOT);
    }

    public /* bridge */ C1091220eOT get(String str) {
        return (C1091220eOT) super.get((Object) str);
    }

    public /* bridge */ C1091220eOT remove(String str) {
        return (C1091220eOT) super.remove((Object) str);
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
        if (!(obj instanceof C1091220eOT)) {
            return false;
        }
        return containsValue((C1091220eOT) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C1091220eOT remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, C1091220eOT> entry) {
        if (size() > 50) {
            return true;
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C1091220eOT get(Object obj) {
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

    public /* bridge */ C1091220eOT getOrDefault(String str, C1091220eOT c1091220eOT) {
        return (C1091220eOT) super.getOrDefault((Object) str, (String) c1091220eOT);
    }

    public final /* bridge */ C1091220eOT getOrDefault(Object obj, C1091220eOT c1091220eOT) {
        if (!(obj instanceof String)) {
            return c1091220eOT;
        }
        return getOrDefault((String) obj, c1091220eOT);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (C1091220eOT) obj2);
    }

    public /* bridge */ boolean remove(String str, C1091220eOT c1091220eOT) {
        return super.remove((Object) str, (Object) c1091220eOT);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof C1091220eOT)) {
            return false;
        }
        return remove((String) obj, (C1091220eOT) obj2);
    }
}
