package com.bytedance.ies.ugc.aweme.hangout.utils;

import java.util.LinkedList;

/* loaded from: classes20.dex */
public final class LimitedSizeQueue<T> extends LinkedList<T> {
    public final int limit;

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    public LimitedSizeQueue(int i) {
        this.limit = i;
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final /* bridge */ T remove(int i) {
        return (T) removeAt(i);
    }

    public /* bridge */ Object removeAt(int i) {
        return super.remove(i);
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
    public boolean add(T t2) {
        super.add(t2);
        while (size() > this.limit) {
            removeFirst();
        }
        return true;
    }
}
