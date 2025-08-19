package com.ss.android.ugc.aweme.homepage.monitor;

import X.InterfaceC212566180j;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes39.dex */
public final class CachedLinkedList<T> extends LinkedList<T> {
    public InterfaceC212566180j<T> fullListener;
    public final int maxSize;

    public final InterfaceC212566180j<T> getFullListener() {
        return this.fullListener;
    }

    public final List<T> cloneAndClear() {
        List<T> list = CollectionsKt___CollectionsKt.toList(this);
        clear();
        return list;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    public final void setFullListener(InterfaceC212566180j<T> interfaceC212566180j) {
        this.fullListener = interfaceC212566180j;
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final /* bridge */ T remove(int i) {
        return (T) removeAt(i);
    }

    public /* bridge */ Object removeAt(int i) {
        return super.remove(i);
    }

    @Override // java.util.LinkedList, java.util.Deque, java.util.Queue
    public boolean offer(T t2) {
        if (size() >= this.maxSize) {
            InterfaceC212566180j<T> interfaceC212566180j = this.fullListener;
            if (interfaceC212566180j != null) {
                interfaceC212566180j.LIZ();
            }
            poll();
        }
        return super.offer(t2);
    }

    public CachedLinkedList(int i, InterfaceC212566180j<T> interfaceC212566180j) {
        this.maxSize = i;
        this.fullListener = interfaceC212566180j;
    }
}
