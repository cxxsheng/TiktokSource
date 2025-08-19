package com.ss.android.ugc.aweme.rank.impl.feed.similar;

import com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class FeedSimilarFetchAdHandler$recordMap$1 extends ThreadSafeLinkedHashMap<String, Boolean> {
    public FeedSimilarFetchAdHandler$recordMap$1() {
        super(5, 0.75f, true);
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(Boolean bool) {
        return super.containsValue((Object) bool);
    }

    public /* bridge */ Boolean get(String str) {
        return (Boolean) super.get((Object) str);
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
        if (!(obj instanceof Boolean)) {
            return false;
        }
        return containsValue((Boolean) obj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Boolean get(Object obj) {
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
    public boolean removeEldestEntry(Map.Entry<String, Boolean> entry) {
        if (size() > 5) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Boolean remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public /* bridge */ Boolean remove(String str) {
        return (Boolean) super.remove((Object) str);
    }

    public /* bridge */ Boolean getOrDefault(String str, Boolean bool) {
        return (Boolean) super.getOrDefault((Object) str, (String) bool);
    }

    public /* bridge */ boolean remove(String str, Boolean bool) {
        return super.remove((Object) str, (Object) bool);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (Boolean) obj2);
    }

    public final /* bridge */ Boolean getOrDefault(Object obj, Boolean bool) {
        if (!(obj instanceof String)) {
            return bool;
        }
        return getOrDefault((String) obj, bool);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof Boolean)) {
            return false;
        }
        return remove((String) obj, (Boolean) obj2);
    }
}
