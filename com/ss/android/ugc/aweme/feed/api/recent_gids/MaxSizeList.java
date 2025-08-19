package com.ss.android.ugc.aweme.feed.api.recent_gids;

import java.util.Collection;
import java.util.LinkedList;

/* loaded from: classes16.dex */
public class MaxSizeList<T> extends LinkedList<T> {
    public final int max;

    public MaxSizeList(int i) {
        this.max = i;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
    public boolean add(T t2) {
        boolean zAdd = super.add(t2);
        while (size() > this.max) {
            removeFirst();
        }
        return zAdd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends T> collection) {
        boolean zAddAll = super.addAll(i, collection);
        while (size() > this.max) {
            removeFirst();
        }
        return zAddAll;
    }
}
