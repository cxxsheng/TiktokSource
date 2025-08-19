package com.ss.android.ugc.aweme.commercialize.pitaya.service;

import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.rank.api.utils.WriteThreadSafeLinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class RecentFeedRecorderService$mAwemeMap$2$1 extends WriteThreadSafeLinkedHashMap<String, JsonElement> {
    public RecentFeedRecorderService$mAwemeMap$2$1(int i) {
        super(i);
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(JsonElement jsonElement) {
        return super.containsValue((Object) jsonElement);
    }

    public /* bridge */ JsonElement get(String str) {
        return (JsonElement) super.get((Object) str);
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
        if (!(obj instanceof JsonElement)) {
            return false;
        }
        return containsValue((JsonElement) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ JsonElement get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // com.ss.android.ugc.aweme.rank.api.utils.WriteThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // com.ss.android.ugc.aweme.rank.api.utils.WriteThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ JsonElement remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, ? extends JsonElement> eldest) {
        Intrinsics.checkNotNullParameter(eldest, "eldest");
        if (size() > RecentFeedRecorderService.LIZ.LJIIJJI().LIZJ()) {
            return true;
        }
        return false;
    }

    public /* bridge */ JsonElement remove(String str) {
        return (JsonElement) super.remove((Object) str);
    }

    public /* bridge */ JsonElement getOrDefault(String str, JsonElement jsonElement) {
        return (JsonElement) super.getOrDefault((Object) str, (String) jsonElement);
    }

    public /* bridge */ boolean remove(String str, JsonElement jsonElement) {
        return super.remove((Object) str, (Object) jsonElement);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (JsonElement) obj2);
    }

    public final /* bridge */ JsonElement getOrDefault(Object obj, JsonElement jsonElement) {
        if (!(obj instanceof String)) {
            return jsonElement;
        }
        return getOrDefault((String) obj, jsonElement);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof JsonElement)) {
            return false;
        }
        return remove((String) obj, (JsonElement) obj2);
    }
}
