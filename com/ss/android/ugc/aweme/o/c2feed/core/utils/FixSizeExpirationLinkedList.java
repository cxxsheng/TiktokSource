package com.ss.android.ugc.aweme.o.c2feed.core.utils;

import X.InterfaceC1023240ccp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class FixSizeExpirationLinkedList<T extends InterfaceC1023240ccp> extends ConcurrentLinkedQueue<T> {
    public final int capacity;
    public final long expirationTime;

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    public final List<T> dropOverDueElement() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterator();
        while (it.hasNext()) {
            T next = it.next();
            if (next.createTime() > System.currentTimeMillis() - this.expirationTime) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public /* bridge */ boolean contains(InterfaceC1023240ccp interfaceC1023240ccp) {
        return super.contains((Object) interfaceC1023240ccp);
    }

    public /* bridge */ boolean remove(InterfaceC1023240ccp interfaceC1023240ccp) {
        return super.remove((Object) interfaceC1023240ccp);
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj != null && !(obj instanceof InterfaceC1023240ccp)) {
            return false;
        }
        return contains((InterfaceC1023240ccp) obj);
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (obj != null && !(obj instanceof InterfaceC1023240ccp)) {
            return false;
        }
        return remove((InterfaceC1023240ccp) obj);
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(T element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (size() + 1 > this.capacity && size() > 0) {
            poll();
        }
        return super.add((FixSizeExpirationLinkedList<T>) element);
    }

    public final T find(T element) {
        T next;
        Intrinsics.checkNotNullParameter(element, "element");
        Iterator<T> it = iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.id(), element.id())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    public final boolean removeById(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = iterator();
        boolean z = false;
        while (it.hasNext()) {
            T next = it.next();
            if (Intrinsics.areEqual(next.id(), id)) {
                remove((Object) next);
                z = true;
            }
        }
        return z;
    }

    public FixSizeExpirationLinkedList(int i, long j) {
        this.capacity = i;
        this.expirationTime = j;
        if (i > 0) {
            if (j > 0) {
                return;
            } else {
                throw new IllegalArgumentException("expirationTime must be greater than 0");
            }
        }
        throw new IllegalArgumentException("capacity must be greater than 0");
    }
}
