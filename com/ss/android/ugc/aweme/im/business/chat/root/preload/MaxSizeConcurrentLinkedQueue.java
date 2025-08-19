package com.ss.android.ugc.aweme.im.business.chat.root.preload;

import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes21.dex */
public final class MaxSizeConcurrentLinkedQueue<T> extends ConcurrentLinkedQueue<T> {
    public final int capacity;

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    public MaxSizeConcurrentLinkedQueue(int i) {
        this.capacity = i;
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue
    public boolean offer(T t2) {
        if (size() + 1 > this.capacity) {
            poll();
        }
        return super.offer(t2);
    }
}
