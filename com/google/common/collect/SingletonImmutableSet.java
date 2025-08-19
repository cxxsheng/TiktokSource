package com.google.common.collect;

import X.AnonymousClass1869;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes39.dex */
public final class SingletonImmutableSet<E> extends ImmutableSet<E> {
    public transient int b;
    public final transient E element;

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // com.google.common.collect.ImmutableSet
    public ImmutableList<E> createAsList() {
        return ImmutableList.of((Object) this.element);
    }

    @Override // com.google.common.collect.ImmutableSet
    public boolean isHashCodeFast() {
        if (this.b != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public AnonymousClass1869<E> iterator() {
        final E e = this.element;
        return (AnonymousClass1869<E>) new AnonymousClass1869<Object>() { // from class: X.186S
            public boolean a;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return !this.a;
            }

            @Override // java.util.Iterator
            public final Object next() {
                if (!this.a) {
                    this.a = true;
                    return e;
                }
                throw new NoSuchElementException();
            }
        };
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.b;
        if (i == 0) {
            int iHashCode = this.element.hashCode();
            this.b = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.element.toString());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.element.equals(obj);
    }

    public SingletonImmutableSet(E e) {
        Preconditions.checkNotNull(e);
        this.element = e;
    }

    public SingletonImmutableSet(E e, int i) {
        this.element = e;
        this.b = i;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] objArr, int i) {
        objArr[i] = this.element;
        return i + 1;
    }
}
