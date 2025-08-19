package com.ss.android.ugc.aweme.emoji.emojicache;

import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: classes47.dex */
public final class FrameBlockingQueue<E> extends LinkedBlockingDeque<E> {
    public final int mFixedSize;

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.concurrent.LinkedBlockingDeque, java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingDeque, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    public FrameBlockingQueue(int i) {
        this.mFixedSize = i;
    }

    @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
    public boolean offer(E e) {
        synchronized (this) {
            if (size() == this.mFixedSize) {
                removeLast();
            }
        }
        return offerFirst(e);
    }
}
