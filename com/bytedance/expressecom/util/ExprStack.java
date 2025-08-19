package com.bytedance.expressecom.util;

import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes39.dex */
public final class ExprStack<E> extends ArrayList<E> {
    public final boolean empty() {
        return isEmpty();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public final E pop() {
        return remove(size() - 1);
    }

    public final E peek() {
        int size = size();
        if (size != 0) {
            return get(size - 1);
        }
        throw new EmptyStackException();
    }

    public final E push(E e) {
        add(e);
        return e;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i) {
        return (E) removeAt(i);
    }

    public /* bridge */ Object removeAt(int i) {
        return super.remove(i);
    }

    public final int search(Object obj) {
        int iLastIndexOf = CollectionsKt___CollectionsKt.lastIndexOf((List<? extends Object>) this, obj);
        if (iLastIndexOf >= 0) {
            return size() - iLastIndexOf;
        }
        return -1;
    }
}
