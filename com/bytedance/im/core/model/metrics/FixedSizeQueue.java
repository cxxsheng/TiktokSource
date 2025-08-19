package com.bytedance.im.core.model.metrics;

import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes37.dex */
public final class FixedSizeQueue<T> implements Iterable<T>, KMappedMarker {
    public final int a;
    public final Queue<T> b = new ConcurrentLinkedQueue();

    /* renamed from: com.bytedance.im.core.model.metrics.FixedSizeQueue$iterator$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Iterator<T>, KMappedMarker {
        public final Iterator<T> a;

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            return this.a.next();
        }

        public AnonymousClass1(FixedSizeQueue<T> fixedSizeQueue) {
            this.a = ((ConcurrentLinkedQueue) fixedSizeQueue.b).iterator();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        return new AnonymousClass1(this);
    }

    public FixedSizeQueue(int i) {
        this.a = i;
    }
}
