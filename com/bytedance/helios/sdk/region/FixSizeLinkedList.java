package com.bytedance.helios.sdk.region;

import X.InterfaceC1248050iTQ;
import java.util.Collection;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes21.dex */
public final class FixSizeLinkedList<T> extends ConcurrentLinkedQueue<T> {
    public final int capacity;
    public final InterfaceC1248050iTQ<T> fixSizeLinkedListListener;

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue
    public synchronized boolean offer(T t2) {
        boolean zOffer;
        InterfaceC1248050iTQ<T> interfaceC1248050iTQ;
        if (size() >= this.capacity && (interfaceC1248050iTQ = this.fixSizeLinkedListListener) != null) {
            interfaceC1248050iTQ.LIZ();
        }
        if (size() + 1 > this.capacity) {
            poll();
        }
        zOffer = super.offer(t2);
        InterfaceC1248050iTQ<T> interfaceC1248050iTQ2 = this.fixSizeLinkedListListener;
        if (interfaceC1248050iTQ2 != null) {
            interfaceC1248050iTQ2.LIZIZ(t2, zOffer);
        }
        return zOffer;
    }

    public FixSizeLinkedList(int i, InterfaceC1248050iTQ<T> interfaceC1248050iTQ, Collection<? extends T> collection) {
        super(collection);
        this.capacity = i;
        this.fixSizeLinkedListListener = interfaceC1248050iTQ;
    }
}
