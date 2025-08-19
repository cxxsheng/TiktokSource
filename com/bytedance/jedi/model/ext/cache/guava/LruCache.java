package com.bytedance.jedi.model.ext.cache.guava;

import X.C345990Dac;
import com.bytedance.jedi.model.cache.AbstractCache;
import com.bytedance.jedi.model.guava.cache.Cache;
import com.bytedance.jedi.model.guava.cache.CacheBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class LruCache<K, V> extends AbstractCache<K, V> {
    public final C345990Dac<K, V> delegate;

    public LruCache() {
        this(-1L);
    }

    @Override // com.bytedance.jedi.model.cache.AbstractCache
    public void clearActual() {
        this.delegate.LIZ.invalidateAll();
    }

    @Override // com.bytedance.jedi.model.cache.AbstractCache
    public List<Pair<K, V>> getAllActual() {
        C345990Dac<K, V> c345990Dac = this.delegate;
        c345990Dac.getClass();
        ArrayList arrayList = new ArrayList();
        ConcurrentMap<K, V> concurrentMapAsMap = c345990Dac.LIZ.asMap();
        Intrinsics.checkNotNullExpressionValue(concurrentMapAsMap, "mRealCache.asMap()");
        for (Map.Entry<K, V> entry : concurrentMapAsMap.entrySet()) {
            arrayList.add(TuplesKt.to(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    @Override // com.bytedance.jedi.model.cache.AbstractCache
    public V getActual(K k) {
        return this.delegate.LIZ.getIfPresent(k);
    }

    public LruCache(long j) {
        Cache cacheBuild;
        if (j > 0) {
            CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
            cacheBuilderNewBuilder.maximumSize(j);
            cacheBuild = cacheBuilderNewBuilder.build();
        } else {
            cacheBuild = CacheBuilder.newBuilder().build();
        }
        Intrinsics.checkNotNullExpressionValue(cacheBuild, "if (maxSize > 0) CacheBu…lder.newBuilder().build()");
        this.delegate = new C345990Dac<>(cacheBuild);
    }

    @Override // com.bytedance.jedi.model.cache.AbstractCache
    public void putActual(K k, V v) {
        C345990Dac<K, V> c345990Dac = this.delegate;
        if (v != null) {
            c345990Dac.LIZ.put(k, v);
        } else {
            c345990Dac.LIZ.invalidate(k);
        }
    }
}
