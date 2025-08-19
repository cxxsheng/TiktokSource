package com.ss.android.ugc.aweme.feed.alien_card.template.util;

import X.C899003Wn;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class AlienCardTemplateIdxManager$alienCardTemplateIdxInfos$1 extends LinkedHashMap<String, C899003Wn> {
    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, C899003Wn>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, C899003Wn>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<C899003Wn> getValues() {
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
    public final /* bridge */ Collection<C899003Wn> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(C899003Wn c899003Wn) {
        return super.containsValue((Object) c899003Wn);
    }

    public /* bridge */ C899003Wn get(String str) {
        return (C899003Wn) super.get((Object) str);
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
        if (!(obj instanceof C899003Wn)) {
            return false;
        }
        return containsValue((C899003Wn) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C899003Wn remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, C899003Wn> entry) {
        if (size() > 20) {
            return true;
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C899003Wn get(Object obj) {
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

    public /* bridge */ C899003Wn remove(String str) {
        return (C899003Wn) super.remove((Object) str);
    }

    public /* bridge */ C899003Wn getOrDefault(String str, C899003Wn c899003Wn) {
        return (C899003Wn) super.getOrDefault((Object) str, (String) c899003Wn);
    }

    public /* bridge */ boolean remove(String str, C899003Wn c899003Wn) {
        return super.remove((Object) str, (Object) c899003Wn);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (C899003Wn) obj2);
    }

    public final /* bridge */ C899003Wn getOrDefault(Object obj, C899003Wn c899003Wn) {
        if (!(obj instanceof String)) {
            return c899003Wn;
        }
        return getOrDefault((String) obj, c899003Wn);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof C899003Wn)) {
            return false;
        }
        return remove((String) obj, (C899003Wn) obj2);
    }
}
