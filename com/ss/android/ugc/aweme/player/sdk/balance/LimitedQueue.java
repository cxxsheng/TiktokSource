package com.ss.android.ugc.aweme.player.sdk.balance;

import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public final class LimitedQueue<T> extends CopyOnWriteArrayList<T> {
    public final int limit;

    public final int getLimit() {
        return this.limit;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    public LimitedQueue(int i) {
        this.limit = i;
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ T remove(int i) {
        return (T) removeAt(i);
    }

    public /* bridge */ Object removeAt(int i) {
        return super.remove(i);
    }

    public final boolean enqueue(T t2) {
        boolean zAdd = add(t2);
        while (size() > this.limit) {
            super.remove(0);
        }
        return zAdd;
    }
}
