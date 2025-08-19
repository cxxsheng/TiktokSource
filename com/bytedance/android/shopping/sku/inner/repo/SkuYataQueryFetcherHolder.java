package com.bytedance.android.shopping.sku.inner.repo;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes53.dex */
public final class SkuYataQueryFetcherHolder extends HashMap<String, SkuYataQueryFetcher> {
    public static final SkuYataQueryFetcherHolder INSTANCE = new SkuYataQueryFetcherHolder();

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, SkuYataQueryFetcher>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, SkuYataQueryFetcher>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<SkuYataQueryFetcher> getValues() {
        return super.values();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<SkuYataQueryFetcher> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(SkuYataQueryFetcher skuYataQueryFetcher) {
        return super.containsValue((Object) skuYataQueryFetcher);
    }

    public /* bridge */ SkuYataQueryFetcher get(String str) {
        return (SkuYataQueryFetcher) super.get((Object) str);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof SkuYataQueryFetcher)) {
            return false;
        }
        return containsValue((SkuYataQueryFetcher) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    public /* bridge */ SkuYataQueryFetcher remove(String str) {
        return (SkuYataQueryFetcher) super.remove((Object) str);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ SkuYataQueryFetcher get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ SkuYataQueryFetcher remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public /* bridge */ SkuYataQueryFetcher getOrDefault(String str, SkuYataQueryFetcher skuYataQueryFetcher) {
        return (SkuYataQueryFetcher) super.getOrDefault((Object) str, (String) skuYataQueryFetcher);
    }

    public /* bridge */ boolean remove(String str, SkuYataQueryFetcher skuYataQueryFetcher) {
        return super.remove((Object) str, (Object) skuYataQueryFetcher);
    }

    public final /* bridge */ SkuYataQueryFetcher getOrDefault(Object obj, SkuYataQueryFetcher skuYataQueryFetcher) {
        if (!(obj instanceof String)) {
            return skuYataQueryFetcher;
        }
        return getOrDefault((String) obj, skuYataQueryFetcher);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (SkuYataQueryFetcher) obj2);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof SkuYataQueryFetcher)) {
            return false;
        }
        return remove((String) obj, (SkuYataQueryFetcher) obj2);
    }
}
