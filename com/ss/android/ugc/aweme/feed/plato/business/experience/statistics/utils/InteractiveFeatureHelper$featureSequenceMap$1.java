package com.ss.android.ugc.aweme.feed.plato.business.experience.statistics.utils;

import X.C03WY;
import com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap;
import com.ss.android.ugc.aweme.feed.experiment.FeatureSequenceReportConfig;
import java.util.Map;

/* loaded from: classes12.dex */
public final class InteractiveFeatureHelper$featureSequenceMap$1 extends ThreadSafeLinkedHashMap<String, C03WY> {
    public InteractiveFeatureHelper$featureSequenceMap$1(int i) {
        super(i, 0.75f, true);
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(C03WY c03wy) {
        return super.containsValue((Object) c03wy);
    }

    public /* bridge */ C03WY get(String str) {
        return (C03WY) super.get((Object) str);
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
        if (!(obj instanceof C03WY)) {
            return false;
        }
        return containsValue((C03WY) obj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C03WY remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C03WY get(Object obj) {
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

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, C03WY> entry) {
        if (size() > ((Number) FeatureSequenceReportConfig.LIZJ.getValue()).intValue()) {
            return true;
        }
        return false;
    }

    public /* bridge */ C03WY remove(String str) {
        return (C03WY) super.remove((Object) str);
    }

    public /* bridge */ C03WY getOrDefault(String str, C03WY c03wy) {
        return (C03WY) super.getOrDefault((Object) str, (String) c03wy);
    }

    public /* bridge */ boolean remove(String str, C03WY c03wy) {
        return super.remove((Object) str, (Object) c03wy);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (C03WY) obj2);
    }

    public final /* bridge */ C03WY getOrDefault(Object obj, C03WY c03wy) {
        if (!(obj instanceof String)) {
            return c03wy;
        }
        return getOrDefault((String) obj, c03wy);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof C03WY)) {
            return false;
        }
        return remove((String) obj, (C03WY) obj2);
    }
}
