package com.bytedance.tools.kcp.modelx.runtime.internal.util;

import Y.AObjectS521S0100000_43;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class ListProxy<A, E> extends AbstractList<E> implements Serializable {
    public final transient Function1<A, E> a;
    public final Lazy cachedElements$delegate;
    public final List<A> list;

    public final List<A> getList() {
        return this.list;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        throw new UnsupportedOperationException();
    }

    public int getSize() {
        return this.list.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i) {
        return (E) removeAt(i);
    }

    public /* bridge */ Object removeAt(int i) {
        return super.remove(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        throw new UnsupportedOperationException();
    }

    public static List lambda$semisugar$cachedElements_delegate$lambda$1$0(ListProxy listProxy) {
        int size = listProxy.list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(null);
        }
        return arrayList;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        return ((List) this.cachedElements$delegate.getValue()).contains(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        E e = (E) ((List) this.cachedElements$delegate.getValue()).get(i);
        if (e == null) {
            E e2 = (E) this.a.invoke(this.list.get(i));
            ((List) this.cachedElements$delegate.getValue()).set(i, e2);
            return e2;
        }
        return e;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ListProxy(List<? extends A> list, Function1<? super A, ? extends E> mapElement) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(mapElement, "mapElement");
        this.list = list;
        this.a = mapElement;
        this.cachedElements$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new AObjectS521S0100000_43(this, 102));
    }
}
