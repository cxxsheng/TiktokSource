package com.ss.android.ugc.aweme.commercialize.pitaya.candidate;

import X.C2028107qG;
import com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel;
import java.util.Map;

/* loaded from: classes36.dex */
public final class CandidateAwemeManagerV2$candidatePool$1 extends ThreadSafeLinkedHashMap<String, C2028107qG> {
    public CandidateAwemeManagerV2$candidatePool$1(int i) {
        super(i, 0.75f, true);
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(C2028107qG c2028107qG) {
        return super.containsValue((Object) c2028107qG);
    }

    public /* bridge */ C2028107qG get(String str) {
        return (C2028107qG) super.get((Object) str);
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
        if (!(obj instanceof C2028107qG)) {
            return false;
        }
        return containsValue((C2028107qG) obj);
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
    public final /* bridge */ C2028107qG get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C2028107qG remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, C2028107qG> entry) {
        int size = size();
        CandidateAwemeManagerV2 candidateAwemeManagerV2 = CandidateAwemeManagerV2.LIZ;
        if (size > ((AdPitayaReRankClientAbModel) CandidateAwemeManagerV2.LIZJ.getValue()).LJJI()) {
            return true;
        }
        return false;
    }

    public /* bridge */ C2028107qG remove(String str) {
        return (C2028107qG) super.remove((Object) str);
    }

    public /* bridge */ C2028107qG getOrDefault(String str, C2028107qG c2028107qG) {
        return (C2028107qG) super.getOrDefault((Object) str, (String) c2028107qG);
    }

    public /* bridge */ boolean remove(String str, C2028107qG c2028107qG) {
        return super.remove((Object) str, (Object) c2028107qG);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (C2028107qG) obj2);
    }

    public final /* bridge */ C2028107qG getOrDefault(Object obj, C2028107qG c2028107qG) {
        if (!(obj instanceof String)) {
            return c2028107qG;
        }
        return getOrDefault((String) obj, c2028107qG);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof C2028107qG)) {
            return false;
        }
        return remove((String) obj, (C2028107qG) obj2);
    }
}
