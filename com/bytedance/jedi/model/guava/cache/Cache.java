package com.bytedance.jedi.model.guava.cache;

import java.util.concurrent.ConcurrentMap;

/* loaded from: classes53.dex */
public interface Cache<K, V> {
    ConcurrentMap<K, V> asMap();

    V getIfPresent(K k);

    void invalidate(K k);

    void invalidateAll();

    void put(K k, V v);
}
