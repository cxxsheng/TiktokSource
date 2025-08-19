package com.ss.android.ugc.aweme.net.monitor;

import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes21.dex */
public final class FixSizeLinkedList<T> extends ConcurrentLinkedQueue<T> {
    public final int capacity;

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    public FixSizeLinkedList(int i) {
        this.capacity = i;
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue
    public synchronized boolean offer(T t2) {
        if (size() + 1 > this.capacity) {
            poll();
        }
        return super.offer(t2);
    }
}
