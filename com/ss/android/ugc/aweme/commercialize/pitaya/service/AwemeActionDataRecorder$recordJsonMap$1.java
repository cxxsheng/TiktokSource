package com.ss.android.ugc.aweme.commercialize.pitaya.service;

import com.ss.android.ugc.aweme.rank.api.utils.WriteThreadSafeLinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class AwemeActionDataRecorder$recordJsonMap$1 extends WriteThreadSafeLinkedHashMap<String, JSONObject> {
    public final /* synthetic */ AwemeActionDataRecorder this$0;

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(JSONObject jSONObject) {
        return super.containsValue((Object) jSONObject);
    }

    public /* bridge */ JSONObject get(String str) {
        return (JSONObject) super.get((Object) str);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj != null && !(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof JSONObject)) {
            return false;
        }
        return containsValue((JSONObject) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ JSONObject get(Object obj) {
        if (obj != null && !(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // com.ss.android.ugc.aweme.rank.api.utils.WriteThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ JSONObject remove(Object obj) {
        if (obj != null && !(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj != null && !(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // com.ss.android.ugc.aweme.rank.api.utils.WriteThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (obj != null && !(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, ? extends JSONObject> eldest) {
        Intrinsics.checkNotNullParameter(eldest, "eldest");
        if (size() > ((Number) this.this$0.LIZLLL.getValue()).intValue()) {
            return true;
        }
        return false;
    }

    public /* bridge */ JSONObject remove(String str) {
        return (JSONObject) super.remove((Object) str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeActionDataRecorder$recordJsonMap$1(AwemeActionDataRecorder awemeActionDataRecorder, int i) {
        super(i);
        this.this$0 = awemeActionDataRecorder;
    }

    public /* bridge */ JSONObject getOrDefault(String str, JSONObject jSONObject) {
        return (JSONObject) super.getOrDefault((Object) str, (String) jSONObject);
    }

    public /* bridge */ boolean remove(String str, JSONObject jSONObject) {
        return super.remove((Object) str, (Object) jSONObject);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (obj != null && !(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (JSONObject) obj2);
    }

    public final /* bridge */ JSONObject getOrDefault(Object obj, JSONObject jSONObject) {
        if (obj != null && !(obj instanceof String)) {
            return jSONObject;
        }
        return getOrDefault((String) obj, jSONObject);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        boolean z;
        if (obj == null) {
            z = true;
        } else {
            z = obj instanceof String;
        }
        if (!z || !(obj2 instanceof JSONObject)) {
            return false;
        }
        return remove((String) obj, (JSONObject) obj2);
    }
}
