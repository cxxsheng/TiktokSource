package com.lynx.ref;

import X.C980400bVj;
import java.util.Collection;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes17.dex */
public final class ShareRef<T> implements Cloneable {
    public static final Collection<C980400bVj> e = new HashSet();
    public final AtomicInteger a;
    public volatile ResourceReleaser<T> b;
    public volatile C980400bVj c;
    public volatile boolean d;

    public int getRefCount() {
        return this.a.get();
    }

    public final void finalize() throws Throwable {
        if (!this.d) {
            LIZ();
        }
        super.finalize();
    }

    public synchronized void release() {
        if (this.d) {
            return;
        }
        this.d = true;
        LIZ();
        this.c = null;
        this.b = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ() {
        if (this.a.decrementAndGet() != 0) {
            return;
        }
        Object obj = this.c.LIZ;
        Collection<C980400bVj> collection = e;
        synchronized (collection) {
            ((HashSet) collection).remove(this.c);
        }
        if (this.b != null) {
            this.b.release(obj);
        }
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public synchronized ShareRef<T> m738clone() {
        if (!this.d) {
            this.a.incrementAndGet();
        } else {
            throw new IllegalStateException("already released");
        }
        return new ShareRef<>(this.a, this.b, this.c);
    }

    public ShareRef(T t2, ResourceReleaser<T> resourceReleaser) {
        this.a = new AtomicInteger(1);
        this.b = resourceReleaser;
        this.c = new C980400bVj(t2);
        Collection<C980400bVj> collection = e;
        synchronized (collection) {
            ((HashSet) collection).add(this.c);
        }
    }

    public ShareRef(AtomicInteger atomicInteger, ResourceReleaser<T> resourceReleaser, C980400bVj c980400bVj) {
        this.a = atomicInteger;
        this.b = resourceReleaser;
        this.c = c980400bVj;
    }
}
