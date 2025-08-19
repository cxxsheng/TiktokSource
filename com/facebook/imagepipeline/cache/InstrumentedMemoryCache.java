package com.facebook.imagepipeline.cache;

import X.InterfaceC1885200z35;
import X.InterfaceC1889420z9t;
import X.InterfaceC1889460z9x;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;

/* loaded from: classes32.dex */
public class InstrumentedMemoryCache<K, V> implements MemoryCache<K, V> {
    public final MemoryCache<K, V> mDelegate;
    public final InterfaceC1889420z9t mTracker;

    public MemoryCache<K, V> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.imagepipeline.cache.MemoryCache
    public boolean contains(InterfaceC1885200z35<K> interfaceC1885200z35) {
        return this.mDelegate.contains(interfaceC1885200z35);
    }

    @Override // com.facebook.imagepipeline.cache.MemoryCache
    public int removeAll(InterfaceC1885200z35<K> interfaceC1885200z35) {
        return this.mDelegate.removeAll(interfaceC1885200z35);
    }

    @Override // com.facebook.imagepipeline.cache.MemoryCache
    public CloseableReference<V> get(K k) {
        CloseableReference<V> closeableReference = this.mDelegate.get(k);
        if (closeableReference == null) {
            this.mTracker.onCacheMiss();
            return closeableReference;
        }
        this.mTracker.onCacheHit(k);
        V v = closeableReference.get();
        if (v instanceof CloseableStaticBitmap) {
            ((InterfaceC1889460z9x) v).hitBitmapMemoryCache();
            return closeableReference;
        }
        ((InterfaceC1889460z9x) v).hitEncodeMemoryCache();
        return closeableReference;
    }

    public InstrumentedMemoryCache(MemoryCache<K, V> memoryCache, InterfaceC1889420z9t interfaceC1889420z9t) {
        this.mDelegate = memoryCache;
        this.mTracker = interfaceC1889420z9t;
    }

    @Override // com.facebook.imagepipeline.cache.MemoryCache
    public CloseableReference<V> cache(K k, CloseableReference<V> closeableReference) {
        this.mTracker.onCachePut();
        return this.mDelegate.cache(k, closeableReference);
    }
}
