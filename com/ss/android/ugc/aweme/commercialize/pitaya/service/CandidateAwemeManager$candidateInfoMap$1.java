package com.ss.android.ugc.aweme.commercialize.pitaya.service;

import X.C13FP;
import X.C20020813Fb;
import com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap;
import java.util.Map;

/* loaded from: classes36.dex */
public final class CandidateAwemeManager$candidateInfoMap$1 extends ThreadSafeLinkedHashMap<String, C20020813Fb> {
    public CandidateAwemeManager$candidateInfoMap$1(int i) {
        super(i, 0.75f, true);
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(C20020813Fb c20020813Fb) {
        return super.containsValue((Object) c20020813Fb);
    }

    public /* bridge */ C20020813Fb get(String str) {
        return (C20020813Fb) super.get((Object) str);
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
        if (!(obj instanceof C20020813Fb)) {
            return false;
        }
        return containsValue((C20020813Fb) obj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C20020813Fb get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C20020813Fb remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, C20020813Fb> entry) {
        int size = size();
        CandidateAwemeManager candidateAwemeManager = CandidateAwemeManager.LIZ;
        if (size > ((C13FP) CandidateAwemeManager.LIZIZ.getValue()).LIZIZ()) {
            return true;
        }
        return false;
    }

    public /* bridge */ C20020813Fb remove(String str) {
        return (C20020813Fb) super.remove((Object) str);
    }

    public /* bridge */ C20020813Fb getOrDefault(String str, C20020813Fb c20020813Fb) {
        return (C20020813Fb) super.getOrDefault((Object) str, (String) c20020813Fb);
    }

    public /* bridge */ boolean remove(String str, C20020813Fb c20020813Fb) {
        return super.remove((Object) str, (Object) c20020813Fb);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (C20020813Fb) obj2);
    }

    public final /* bridge */ C20020813Fb getOrDefault(Object obj, C20020813Fb c20020813Fb) {
        if (!(obj instanceof String)) {
            return c20020813Fb;
        }
        return getOrDefault((String) obj, c20020813Fb);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof C20020813Fb)) {
            return false;
        }
        return remove((String) obj, (C20020813Fb) obj2);
    }
}
