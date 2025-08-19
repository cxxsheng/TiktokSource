package com.ss.android.ugc.aweme.live.controller;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes17.dex */
public final class LiveLocalLifeControllerProvider$roomControllerCache$1 extends LinkedHashMap<String, LiveLocalLifeControllerManager> {
    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, LiveLocalLifeControllerManager>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, LiveLocalLifeControllerManager>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<LiveLocalLifeControllerManager> getValues() {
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
    public final /* bridge */ Collection<LiveLocalLifeControllerManager> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(LiveLocalLifeControllerManager liveLocalLifeControllerManager) {
        return super.containsValue((Object) liveLocalLifeControllerManager);
    }

    public /* bridge */ LiveLocalLifeControllerManager get(String str) {
        return (LiveLocalLifeControllerManager) super.get((Object) str);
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
        if (!(obj instanceof LiveLocalLifeControllerManager)) {
            return false;
        }
        return containsValue((LiveLocalLifeControllerManager) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ LiveLocalLifeControllerManager get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ LiveLocalLifeControllerManager remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, LiveLocalLifeControllerManager> entry) {
        if (size() > 6) {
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

    public /* bridge */ LiveLocalLifeControllerManager remove(String str) {
        return (LiveLocalLifeControllerManager) super.remove((Object) str);
    }

    public /* bridge */ LiveLocalLifeControllerManager getOrDefault(String str, LiveLocalLifeControllerManager liveLocalLifeControllerManager) {
        return (LiveLocalLifeControllerManager) super.getOrDefault((Object) str, (String) liveLocalLifeControllerManager);
    }

    public /* bridge */ boolean remove(String str, LiveLocalLifeControllerManager liveLocalLifeControllerManager) {
        return super.remove((Object) str, (Object) liveLocalLifeControllerManager);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (LiveLocalLifeControllerManager) obj2);
    }

    public final /* bridge */ LiveLocalLifeControllerManager getOrDefault(Object obj, LiveLocalLifeControllerManager liveLocalLifeControllerManager) {
        if (!(obj instanceof String)) {
            return liveLocalLifeControllerManager;
        }
        return getOrDefault((String) obj, liveLocalLifeControllerManager);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof LiveLocalLifeControllerManager)) {
            return false;
        }
        return remove((String) obj, (LiveLocalLifeControllerManager) obj2);
    }
}
