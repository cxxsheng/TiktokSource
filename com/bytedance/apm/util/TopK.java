package com.bytedance.apm.util;

import Y.AComparatorS80S0000000_27;
import java.lang.Comparable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/* loaded from: classes21.dex */
public class TopK<E extends Comparable> {
    public int maxSize;
    public PriorityQueue<E> queue;

    public void clear() {
        this.queue.clear();
    }

    public int size() {
        return this.queue.size();
    }

    public List<E> toList() {
        return new ArrayList(this.queue);
    }

    public List<E> sortedList() {
        ArrayList arrayList = new ArrayList(this.queue);
        Collections.sort(arrayList);
        return arrayList;
    }

    public TopK(int i) {
        if (i > 0) {
            this.maxSize = i;
            this.queue = new PriorityQueue<>(i, new AComparatorS80S0000000_27(5));
            return;
        }
        throw new IllegalStateException();
    }

    public void add(E e) {
        if (this.queue.size() < this.maxSize) {
            this.queue.add(e);
        } else {
            if (e.compareTo(this.queue.peek()) <= 0) {
                return;
            }
            this.queue.poll();
            this.queue.add(e);
        }
    }
}
