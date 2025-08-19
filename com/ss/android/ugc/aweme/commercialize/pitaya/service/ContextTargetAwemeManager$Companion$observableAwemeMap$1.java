package com.ss.android.ugc.aweme.commercialize.pitaya.service;

import X.C20021113Fe;
import com.ss.android.ugc.aweme.rank.api.utils.WriteThreadSafeLinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ContextTargetAwemeManager$Companion$observableAwemeMap$1 extends WriteThreadSafeLinkedHashMap<String, C20021113Fe> {
    public ContextTargetAwemeManager$Companion$observableAwemeMap$1() {
        super(16);
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(C20021113Fe c20021113Fe) {
        return super.containsValue((Object) c20021113Fe);
    }

    public /* bridge */ C20021113Fe get(String str) {
        return (C20021113Fe) super.get((Object) str);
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
        if (!(obj instanceof C20021113Fe)) {
            return false;
        }
        return containsValue((C20021113Fe) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C20021113Fe get(Object obj) {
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
    public final /* bridge */ C20021113Fe remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, C20021113Fe> eldest) {
        Intrinsics.checkNotNullParameter(eldest, "eldest");
        if (size() > ContextTargetAwemeManager.LIZ.getValue().LJJIFFI()) {
            return true;
        }
        return false;
    }

    public /* bridge */ C20021113Fe remove(String str) {
        return (C20021113Fe) super.remove((Object) str);
    }

    public /* bridge */ C20021113Fe getOrDefault(String str, C20021113Fe c20021113Fe) {
        return (C20021113Fe) super.getOrDefault((Object) str, (String) c20021113Fe);
    }

    public /* bridge */ boolean remove(String str, C20021113Fe c20021113Fe) {
        return super.remove((Object) str, (Object) c20021113Fe);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (C20021113Fe) obj2);
    }

    public final /* bridge */ C20021113Fe getOrDefault(Object obj, C20021113Fe c20021113Fe) {
        if (!(obj instanceof String)) {
            return c20021113Fe;
        }
        return getOrDefault((String) obj, c20021113Fe);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof C20021113Fe)) {
            return false;
        }
        return remove((String) obj, (C20021113Fe) obj2);
    }
}
