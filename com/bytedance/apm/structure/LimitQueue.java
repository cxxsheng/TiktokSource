package com.bytedance.apm.structure;

import java.util.LinkedList;

/* loaded from: classes20.dex */
public class LimitQueue<T> {
    public LinkedList<T> list = new LinkedList<>();
    public int maxSize;

    public LinkedList<T> toList() {
        return this.list;
    }

    public void clear() {
        this.list.clear();
    }

    public boolean isEmpty() {
        return this.list.isEmpty();
    }

    public int size() {
        return this.list.size();
    }

    public LimitQueue(int i) {
        this.maxSize = i;
    }

    public void enqueue(T t2) {
        if (this.list.size() > this.maxSize) {
            this.list.removeFirst();
        }
        this.list.addLast(t2);
    }
}
