package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* loaded from: classes3.dex */
public interface ListenableFuture<V> extends Future<V> {
    void LIZLLL(Executor executor, Runnable runnable);
}
