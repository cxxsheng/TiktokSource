package com.ss.android.ugc.aweme.feed.model;

import io.reactivex.functions.Consumer;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LimitedQueue<E> extends LinkedList<E> {
    public final Consumer<E> action;
    public final int limit;

    public final Consumer<E> getAction() {
        return this.action;
    }

    public final int getLimit() {
        return this.limit;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i) {
        return (E) removeAt(i);
    }

    public /* bridge */ Object removeAt(int i) {
        return super.remove(i);
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
    public boolean add(E e) {
        boolean zAdd = super.add(e);
        while (size() > this.limit) {
            this.action.accept(remove());
        }
        return zAdd;
    }

    public LimitedQueue(int i, Consumer<E> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.limit = i;
        this.action = action;
    }
}
