package com.google.common.cache;

import com.google.common.base.Preconditions;
import java.util.AbstractMap;

/* loaded from: classes47.dex */
public final class RemovalNotification<K, V> extends AbstractMap.SimpleImmutableEntry<K, V> {
    public static final long serialVersionUID = 0;
    public final RemovalCause cause;

    public RemovalCause getCause() {
        return this.cause;
    }

    public boolean wasEvicted() {
        return this.cause.wasEvicted();
    }

    public static <K, V> RemovalNotification<K, V> create(K k, V v, RemovalCause removalCause) {
        return new RemovalNotification<>(k, v, removalCause);
    }

    public RemovalNotification(K k, V v, RemovalCause removalCause) {
        super(k, v);
        Preconditions.checkNotNull(removalCause);
        this.cause = removalCause;
    }
}
