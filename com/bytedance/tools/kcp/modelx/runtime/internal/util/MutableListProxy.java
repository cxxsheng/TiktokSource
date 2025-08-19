package com.bytedance.tools.kcp.modelx.runtime.internal.util;

import Y.AObjectS521S0100000_43;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes39.dex */
public class MutableListProxy<A, E> extends AbstractMutableList<E> implements Serializable {
    public final transient Function1<A, E> a;
    public final transient Function1<E, A> b;
    public final Lazy cachedElements$delegate;
    public final List<A> list;

    public final List<A> getList() {
        return this.list;
    }

    @Override // kotlin.collections.AbstractMutableList
    public int getSize() {
        return this.list.size();
    }

    public final List<E> LIZ() {
        return (List) this.cachedElements$delegate.getValue();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.list.clear();
        LIZ().clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        return LIZ().contains(obj);
    }

    public static List lambda$semisugar$cachedElements_delegate$lambda$1$0(MutableListProxy mutableListProxy) {
        int size = mutableListProxy.list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(null);
        }
        return arrayList;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        LIZ().addAll(elements);
        return CollectionsKt__MutableCollectionsKt.addAll(this.list, SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(elements), this.b));
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        E e = LIZ().get(i);
        if (e == null) {
            E e2 = (E) this.a.invoke(this.list.get(i));
            LIZ().set(i, e2);
            return e2;
        }
        return e;
    }

    @Override // kotlin.collections.AbstractMutableList
    public E removeAt(int i) {
        A aRemove = this.list.remove(i);
        E eRemove = LIZ().remove(i);
        if (eRemove == null) {
            return this.a.invoke(aRemove);
        }
        return eRemove;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E element) {
        Intrinsics.checkNotNullParameter(element, "element");
        LIZ().add(element);
        return this.list.add(this.b.invoke(element));
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public void add(int i, E element) {
        Intrinsics.checkNotNullParameter(element, "element");
        LIZ().add(i, element);
        this.list.add(i, this.b.invoke(element));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        LIZ().addAll(i, elements);
        List<A> list = this.list;
        Function1<E, A> function1 = this.b;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(elements, 10));
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            arrayList.add(function1.invoke(it.next()));
        }
        return list.addAll(i, arrayList);
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public E set(int i, E element) {
        Intrinsics.checkNotNullParameter(element, "element");
        Object obj = this.list.set(i, this.b.invoke(element));
        E e = LIZ().set(i, element);
        if (e == null) {
            return (E) this.a.invoke(obj);
        }
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MutableListProxy(List<A> list, Function1<? super A, ? extends E> mapElement, Function1<? super E, ? extends A> unmapElement) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(mapElement, "mapElement");
        Intrinsics.checkNotNullParameter(unmapElement, "unmapElement");
        this.list = list;
        this.a = mapElement;
        this.b = unmapElement;
        this.cachedElements$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new AObjectS521S0100000_43(this, 103));
    }
}
