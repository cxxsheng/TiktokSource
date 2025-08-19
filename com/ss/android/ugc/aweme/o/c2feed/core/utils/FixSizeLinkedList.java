package com.ss.android.ugc.aweme.o.c2feed.core.utils;

import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes17.dex */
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
        if (i > 0) {
        } else {
            throw new IllegalArgumentException("capacity must be greater than 0");
        }
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(T t2) {
        if (size() + 1 > this.capacity) {
            poll();
        }
        return super.add(t2);
    }
}
