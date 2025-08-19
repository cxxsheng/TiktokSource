package com.ss.android.ugc.aweme.feed.desc.utils;

import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes12.dex */
public final class SearchEntityTextExtraRepo$sceneMap$1 extends LinkedHashMap<String, Map<String, List<? extends TextExtraStruct>>> {
    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Map<String, List<TextExtraStruct>>>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, Map<String, List<TextExtraStruct>>>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Map<String, List<TextExtraStruct>>> getValues() {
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
    public final /* bridge */ Collection<Map<String, List<TextExtraStruct>>> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(Map<String, List<TextExtraStruct>> map) {
        return super.containsValue((Object) map);
    }

    public /* bridge */ Map<String, List<TextExtraStruct>> get(String str) {
        return (Map) super.get((Object) str);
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
        if (!TypeIntrinsics.isMutableMap(obj)) {
            return false;
        }
        return containsValue((Map<String, List<TextExtraStruct>>) obj);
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
    public boolean removeEldestEntry(Map.Entry<String, Map<String, List<? extends TextExtraStruct>>> entry) {
        if (size() > 16) {
            return true;
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Map<String, List<TextExtraStruct>> get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Map<String, List<TextExtraStruct>> remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public /* bridge */ Map<String, List<TextExtraStruct>> remove(String str) {
        return (Map) super.remove((Object) str);
    }

    public /* bridge */ Map<String, List<TextExtraStruct>> getOrDefault(String str, Map<String, List<TextExtraStruct>> map) {
        return (Map) super.getOrDefault((Object) str, (String) map);
    }

    public /* bridge */ boolean remove(String str, Map<String, List<TextExtraStruct>> map) {
        return super.remove((Object) str, (Object) map);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (Map<String, List<TextExtraStruct>>) obj2);
    }

    public final /* bridge */ Map getOrDefault(Object obj, Map map) {
        if (!(obj instanceof String)) {
            return map;
        }
        return getOrDefault((String) obj, (Map<String, List<TextExtraStruct>>) map);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !TypeIntrinsics.isMutableMap(obj2)) {
            return false;
        }
        return remove((String) obj, (Map<String, List<TextExtraStruct>>) obj2);
    }
}
