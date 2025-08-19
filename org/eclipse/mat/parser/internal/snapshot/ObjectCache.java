package org.eclipse.mat.parser.internal.snapshot;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.eclipse.mat.collect.HashMapIntObject;

/* loaded from: classes49.dex */
public abstract class ObjectCache<E> {
    public final List<LinkedList<Entry<E>>> lfus = new ArrayList(5);
    public int lowestNonEmptyLfu;
    public final HashMapIntObject<Entry<E>> map;
    public int maxLfuBuckets;
    public int maxSize;

    public static class Entry<E> {
        public int key;
        public int numUsages;
        public E object;
    }

    public abstract E load(int i);

    public synchronized void clear() {
        this.map.clear();
        this.lfus.clear();
    }

    public LinkedList<Entry<E>> getLowestNonEmptyLfu() {
        LinkedList<Entry<E>> linkedListLfu = null;
        for (int i = this.lowestNonEmptyLfu; i < this.lfus.size(); i++) {
            linkedListLfu = lfu(i);
            if (linkedListLfu.size() != 0) {
                this.lowestNonEmptyLfu = i;
                return linkedListLfu;
            }
        }
        return linkedListLfu;
    }

    public void removeLeastValuableNode() {
        this.map.remove(getLowestNonEmptyLfu().remove(r1.size() - 1).key);
    }

    public ObjectCache(int i) {
        this.maxSize = i;
        this.map = new HashMapIntObject<>(i);
        this.maxLfuBuckets = i / 3;
    }

    public void revalueEntry(Entry<E> entry) {
        LinkedList<Entry<E>> linkedListLfu = lfu(entry.numUsages);
        int i = entry.numUsages + 1;
        entry.numUsages = i;
        LinkedList<Entry<E>> linkedListLfu2 = lfu(i);
        linkedListLfu.remove(entry);
        linkedListLfu2.addFirst(entry);
    }

    public synchronized void doInsert(Entry<E> entry) {
        lfu(entry.numUsages).addFirst(entry);
        Entry<E> entryPut = this.map.put(entry.key, entry);
        this.lowestNonEmptyLfu = 0;
        if (entryPut != null) {
            lfu(entryPut.numUsages).remove(entryPut);
        }
    }

    public synchronized E get(int i) {
        Entry<E> entry;
        entry = this.map.get(i);
        if (entry != null) {
            revalueEntry(entry);
        } else {
            entry = new Entry<>();
            entry.object = load(i);
            entry.key = i;
            doInsert(entry);
            while (this.map.size() > this.maxSize) {
                removeLeastValuableNode();
            }
        }
        return entry.object;
    }

    public final LinkedList<Entry<E>> lfu(int i) {
        int iMin = Math.min(this.maxLfuBuckets, i);
        if (iMin >= this.lfus.size()) {
            LinkedList<Entry<E>> linkedList = new LinkedList<>();
            this.lfus.add(iMin, linkedList);
            return linkedList;
        }
        return this.lfus.get(iMin);
    }
}
