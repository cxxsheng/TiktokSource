package com.google.common.collect;

import X.AbstractC212692185f;
import X.C185E;
import X.C212696185j;
import X.C212697185k;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes39.dex */
public final class Lists {

    public static class TransformingRandomAccessList<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
        public static final long serialVersionUID = 0;
        public final List<F> fromList;
        public final Function<? super F, ? extends T> function;

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.fromList.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.fromList.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i) {
            return this.function.apply(this.fromList.get(i));
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i) {
            final ListIterator<F> listIterator = this.fromList.listIterator(i);
            return new AbstractC212692185f<F, T>(listIterator) { // from class: X.185h
                @Override // X.AbstractC212693185g
                public final T LIZ(F f) {
                    return this.b.function.apply(f);
                }
            };
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i) {
            return this.function.apply(this.fromList.remove(i));
        }

        public TransformingRandomAccessList(List<F> list, Function<? super F, ? extends T> function) {
            Preconditions.checkNotNull(list);
            this.fromList = list;
            Preconditions.checkNotNull(function);
            this.function = function;
        }
    }

    public static class TransformingSequentialList<F, T> extends AbstractSequentialList<T> implements Serializable {
        public static final long serialVersionUID = 0;
        public final List<F> fromList;
        public final Function<? super F, ? extends T> function;

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.fromList.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i) {
            final ListIterator<F> listIterator = this.fromList.listIterator(i);
            return new AbstractC212692185f<F, T>(listIterator) { // from class: X.185i
                @Override // X.AbstractC212693185g
                public final T LIZ(F f) {
                    return this.b.function.apply(f);
                }
            };
        }

        public TransformingSequentialList(List<F> list, Function<? super F, ? extends T> function) {
            Preconditions.checkNotNull(list);
            this.fromList = list;
            Preconditions.checkNotNull(function);
            this.function = function;
        }
    }

    public static class OnePlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {
        public static final long serialVersionUID = 0;
        public final E first;
        public final E[] rest;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return Ints.LIZ(this.rest.length + 1);
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int i) {
            Preconditions.checkElementIndex(i, size());
            if (i == 0) {
                return this.first;
            }
            return this.rest[i - 1];
        }

        public OnePlusArrayList(E e, E[] eArr) {
            this.first = e;
            Preconditions.checkNotNull(eArr);
            this.rest = eArr;
        }
    }

    public static <E> ArrayList<E> LIZ(E... eArr) {
        Preconditions.checkNotNull(eArr);
        int length = eArr.length;
        C185E.LIZIZ(length, "arraySize");
        ArrayList<E> arrayList = new ArrayList<>(Ints.LIZ(length + 5 + (length / 10)));
        Collections.addAll(arrayList, eArr);
        return arrayList;
    }

    public static <E> ArrayList<E> newArrayList(Iterable<? extends E> iterable) {
        Preconditions.checkNotNull(iterable);
        if (iterable instanceof Collection) {
            return new ArrayList<>((Collection) iterable);
        }
        Iterator<? extends E> it = iterable.iterator();
        ArrayList<E> arrayList = new ArrayList<>();
        Iterators.LIZ(arrayList, it);
        return arrayList;
    }

    public static <F, T> List<T> LIZIZ(List<F> list, Function<? super F, ? extends T> function) {
        if (list instanceof RandomAccess) {
            return new TransformingRandomAccessList(list, function);
        }
        return new TransformingSequentialList(list, function);
    }

    public static <T> List<List<T>> partition(List<T> list, int i) {
        boolean z;
        Preconditions.checkNotNull(list);
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        if (list instanceof RandomAccess) {
            return new C212696185j(list, i);
        }
        return new C212697185k(list, i);
    }
}
