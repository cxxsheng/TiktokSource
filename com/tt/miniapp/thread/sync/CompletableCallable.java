package com.tt.miniapp.thread.sync;

import java.util.concurrent.Callable;

/* loaded from: classes30.dex */
public class CompletableCallable<V> implements Callable<V> {
    public Function<V> innerFunction;

    @Override // java.util.concurrent.Callable
    public V call() {
        return this.innerFunction.fun();
    }

    public CompletableCallable(Function function) {
        this.innerFunction = function;
    }

    public CompletableCallable(final Runnable runnable) {
        this.innerFunction = new Function<V>() { // from class: com.tt.miniapp.thread.sync.CompletableCallable.1
            @Override // com.tt.miniapp.thread.sync.Function
            public V fun() {
                runnable.run();
                return null;
            }
        };
    }
}
