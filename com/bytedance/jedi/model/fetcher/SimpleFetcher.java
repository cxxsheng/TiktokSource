package com.bytedance.jedi.model.fetcher;

/* loaded from: classes38.dex */
public abstract class SimpleFetcher<K, V> extends AbstractFetcher<K, V, K, V> {
    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final K convertKeyActual(K k) {
        return k;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final V convertValActual(K k, V v) {
        return v;
    }
}
