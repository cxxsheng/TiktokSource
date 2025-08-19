package com.google.common.collect;

import X.AnonymousClass1854;
import java.io.Serializable;

/* loaded from: classes39.dex */
public class ImmutableEntry<K, V> extends AnonymousClass1854<K, V> implements Serializable {
    public static final long serialVersionUID = 0;
    public final K key;
    public final V value;

    @Override // X.AnonymousClass1854, java.util.Map.Entry
    public final K getKey() {
        return this.key;
    }

    @Override // X.AnonymousClass1854, java.util.Map.Entry
    public final V getValue() {
        return this.value;
    }

    @Override // X.AnonymousClass1854, java.util.Map.Entry
    public final V setValue(V v) {
        throw new UnsupportedOperationException();
    }

    public ImmutableEntry(K k, V v) {
        this.key = k;
        this.value = v;
    }
}
