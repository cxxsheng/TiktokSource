package com.bytedance.codecx.base;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class RefCountDelegate implements RefCounted {
    public final AtomicInteger refCount = new AtomicInteger(1);
    public final Runnable releaseCallback;

    @Override // com.bytedance.codecx.base.RefCounted
    public void retain() {
        this.refCount.incrementAndGet();
    }

    @Override // com.bytedance.codecx.base.RefCounted
    public void release() {
        Runnable runnable;
        if (this.refCount.decrementAndGet() == 0 && (runnable = this.releaseCallback) != null) {
            runnable.run();
        }
    }

    public RefCountDelegate(Runnable runnable) {
        this.releaseCallback = runnable;
    }
}
