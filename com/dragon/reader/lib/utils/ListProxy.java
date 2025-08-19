package com.dragon.reader.lib.utils;

import X.InterfaceC2215971BhQ;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.markers.KMutableList;

/* loaded from: classes43.dex */
public final class ListProxy<T> extends CopyOnWriteArrayList<T> implements List<T>, KMutableList {
    public InterfaceC2215971BhQ<T> insertObserver;

    public ListProxy() {
    }

    public final InterfaceC2215971BhQ<T> getInsertObserver() {
        return this.insertObserver;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    public final void setInsertObserver(InterfaceC2215971BhQ<T> interfaceC2215971BhQ) {
        this.insertObserver = interfaceC2215971BhQ;
    }

    public ListProxy(Collection<? extends T> collection) {
        this();
        addAll(collection);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ T remove(int i) {
        return (T) removeAt(i);
    }

    public /* bridge */ Object removeAt(int i) {
        return super.remove(i);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public boolean add(T t2) {
        InterfaceC2215971BhQ<T> interfaceC2215971BhQ;
        boolean zAdd = super.add(t2);
        if (zAdd && (interfaceC2215971BhQ = this.insertObserver) != null) {
            interfaceC2215971BhQ.LIZ(t2);
        }
        return zAdd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        InterfaceC2215971BhQ<T> interfaceC2215971BhQ;
        boolean zAddAll = super.addAll(collection);
        if (zAddAll && (interfaceC2215971BhQ = this.insertObserver) != null) {
            interfaceC2215971BhQ.LIZIZ(collection);
        }
        return zAddAll;
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public T set(int i, T t2) {
        T t3 = (T) super.set(i, t2);
        InterfaceC2215971BhQ<T> interfaceC2215971BhQ = this.insertObserver;
        if (interfaceC2215971BhQ != null) {
            interfaceC2215971BhQ.LIZ(t2);
        }
        return t3;
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public void add(int i, T t2) {
        super.add(i, t2);
        InterfaceC2215971BhQ<T> interfaceC2215971BhQ = this.insertObserver;
        if (interfaceC2215971BhQ != null) {
            interfaceC2215971BhQ.LIZ(t2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public boolean addAll(int i, Collection<? extends T> collection) {
        InterfaceC2215971BhQ<T> interfaceC2215971BhQ;
        boolean zAddAll = super.addAll(i, collection);
        if (zAddAll && (interfaceC2215971BhQ = this.insertObserver) != null) {
            interfaceC2215971BhQ.LIZIZ(collection);
        }
        return zAddAll;
    }
}
