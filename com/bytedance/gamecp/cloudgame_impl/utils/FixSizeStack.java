package com.bytedance.gamecp.cloudgame_impl.utils;

import java.util.ArrayDeque;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class FixSizeStack<T> extends ArrayDeque<T> {
    public final int maxSize;

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayDeque, java.util.Deque, java.util.Queue
    public T poll() {
        T t2;
        synchronized (this) {
            t2 = (T) super.poll();
        }
        return t2;
    }

    public FixSizeStack(int i) {
        super(i);
        this.maxSize = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayDeque, java.lang.Iterable
    public void forEach(Consumer<? super T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        synchronized (this) {
            super.forEach(action);
        }
    }

    @Override // java.util.ArrayDeque, java.util.Deque
    public void push(T t2) {
        synchronized (this) {
            if (size() == this.maxSize) {
                pollFirst();
            }
            super.push(t2);
        }
    }
}
