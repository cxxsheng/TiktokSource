package com.facebook.imagepipeline.cache;

import X.InterfaceC1885200z35;
import com.facebook.common.references.CloseableReference;

/* loaded from: classes32.dex */
public interface MemoryCache<K, V> {
    CloseableReference<V> cache(K k, CloseableReference<V> closeableReference);

    boolean contains(InterfaceC1885200z35<K> interfaceC1885200z35);

    CloseableReference<V> get(K k);

    int removeAll(InterfaceC1885200z35<K> interfaceC1885200z35);
}
