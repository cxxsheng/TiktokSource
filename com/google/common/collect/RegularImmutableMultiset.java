package com.google.common.collect;

import X.AnonymousClass1861;
import X.AnonymousClass1862;
import X.AnonymousClass1866;
import X.C186T;
import X.InterfaceC212706185t;
import X.InterfaceC212708185v;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.Set;

/* loaded from: classes39.dex */
public class RegularImmutableMultiset<E> extends ImmutableMultiset<E> {
    public static final RegularImmutableMultiset<Object> EMPTY = new RegularImmutableMultiset<>(new AnonymousClass1862());
    public final transient int c;
    public final transient AnonymousClass1862<E> contents;
    public transient ImmutableSet<E> d;

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, X.InterfaceC212708185v
    public int size() {
        return this.c;
    }

    public final class ElementSet extends ImmutableSet.Indexed<E> {
        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return RegularImmutableMultiset.this.contents.LIZJ;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return RegularImmutableMultiset.this.contains(obj);
        }

        @Override // com.google.common.collect.ImmutableSet.Indexed
        public E get(int i) {
            AnonymousClass1862<E> anonymousClass1862 = RegularImmutableMultiset.this.contents;
            Preconditions.checkElementIndex(i, anonymousClass1862.LIZJ);
            return (E) anonymousClass1862.LIZ[i];
        }

        public ElementSet(C186T c186t) {
        }
    }

    @Override // com.google.common.collect.ImmutableMultiset, X.InterfaceC212708185v
    public /* bridge */ /* synthetic */ Set elementSet() {
        return elementSet();
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new SerializedForm(this);
    }

    @Override // com.google.common.collect.ImmutableMultiset, X.InterfaceC212708185v
    public ImmutableSet<E> elementSet() {
        ImmutableSet<E> immutableSet = this.d;
        if (immutableSet == null) {
            ElementSet elementSet = new ElementSet(null);
            this.d = elementSet;
            return elementSet;
        }
        return immutableSet;
    }

    public static class SerializedForm implements Serializable {
        public static final long serialVersionUID = 0;
        public final int[] counts;
        public final Object[] elements;

        public Object readResolve() {
            AnonymousClass1866 anonymousClass1866 = new AnonymousClass1866(this.elements.length);
            int i = 0;
            while (true) {
                Object[] objArr = this.elements;
                if (i < objArr.length) {
                    anonymousClass1866.LJ(this.counts[i], objArr[i]);
                    i++;
                } else {
                    return anonymousClass1866.LJFF();
                }
            }
        }

        public SerializedForm(InterfaceC212708185v<?> interfaceC212708185v) {
            int size = interfaceC212708185v.entrySet().size();
            this.elements = new Object[size];
            this.counts = new int[size];
            int i = 0;
            for (InterfaceC212706185t<?> interfaceC212706185t : interfaceC212708185v.entrySet()) {
                this.elements[i] = interfaceC212706185t.getElement();
                this.counts[i] = interfaceC212706185t.getCount();
                i++;
            }
        }
    }

    @Override // com.google.common.collect.ImmutableMultiset, X.InterfaceC212708185v
    public int count(Object obj) {
        AnonymousClass1862<E> anonymousClass1862 = this.contents;
        int iLIZJ = anonymousClass1862.LIZJ(obj);
        if (iLIZJ == -1) {
            return 0;
        }
        return anonymousClass1862.LIZIZ[iLIZJ];
    }

    @Override // com.google.common.collect.ImmutableMultiset
    public InterfaceC212706185t<E> getEntry(int i) {
        AnonymousClass1862<E> anonymousClass1862 = this.contents;
        Preconditions.checkElementIndex(i, anonymousClass1862.LIZJ);
        return new AnonymousClass1861(anonymousClass1862, i);
    }

    public RegularImmutableMultiset(AnonymousClass1862<E> anonymousClass1862) {
        this.contents = anonymousClass1862;
        long jLIZIZ = 0;
        for (int i = 0; i < anonymousClass1862.LIZJ; i++) {
            jLIZIZ += anonymousClass1862.LIZIZ(i);
        }
        this.c = Ints.LIZ(jLIZIZ);
    }
}
