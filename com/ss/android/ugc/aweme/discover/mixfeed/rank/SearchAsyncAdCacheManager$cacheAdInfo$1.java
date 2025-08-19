package com.ss.android.ugc.aweme.discover.mixfeed.rank;

import X.C890560Ypv;
import com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap;
import java.util.Map;

/* loaded from: classes36.dex */
public final class SearchAsyncAdCacheManager$cacheAdInfo$1 extends ThreadSafeLinkedHashMap<Integer, C890560Ypv> {
    public SearchAsyncAdCacheManager$cacheAdInfo$1() {
        super(30, 0.75f, true);
    }

    public /* bridge */ boolean containsKey(Integer num) {
        return super.containsKey((Object) num);
    }

    public /* bridge */ boolean containsValue(C890560Ypv c890560Ypv) {
        return super.containsValue((Object) c890560Ypv);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        return containsKey((Integer) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof C890560Ypv)) {
            return false;
        }
        return containsValue((C890560Ypv) obj);
    }

    public /* bridge */ C890560Ypv get(int i) {
        return (C890560Ypv) super.get((Object) Integer.valueOf(i));
    }

    public /* bridge */ C890560Ypv remove(int i) {
        return (C890560Ypv) super.remove((Object) Integer.valueOf(i));
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<Integer, C890560Ypv> entry) {
        if (size() > 30) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C890560Ypv get(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        return get(((Number) obj).intValue());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        return get(((Number) obj).intValue());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        return remove(((Number) obj).intValue());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C890560Ypv remove(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        return remove(((Number) obj).intValue());
    }

    public /* bridge */ C890560Ypv getOrDefault(Integer num, C890560Ypv c890560Ypv) {
        return (C890560Ypv) super.getOrDefault((Object) num, (Integer) c890560Ypv);
    }

    public /* bridge */ boolean remove(Integer num, C890560Ypv c890560Ypv) {
        return super.remove((Object) num, (Object) c890560Ypv);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof Integer)) {
            return obj2;
        }
        return getOrDefault((Integer) obj, (C890560Ypv) obj2);
    }

    public final /* bridge */ C890560Ypv getOrDefault(Object obj, C890560Ypv c890560Ypv) {
        if (!(obj instanceof Integer)) {
            return c890560Ypv;
        }
        return getOrDefault((Integer) obj, c890560Ypv);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof Integer) || !(obj2 instanceof C890560Ypv)) {
            return false;
        }
        return remove((Integer) obj, (C890560Ypv) obj2);
    }
}
