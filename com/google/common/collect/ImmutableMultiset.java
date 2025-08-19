package com.google.common.collect;

import X.AnonymousClass1851;
import X.AnonymousClass1866;
import X.AnonymousClass1867;
import X.AnonymousClass1869;
import X.InterfaceC212706185t;
import X.InterfaceC212708185v;
import com.google.common.collect.ImmutableSet;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes39.dex */
public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements InterfaceC212708185v<E> {
    public transient ImmutableList<E> a;
    public transient ImmutableSet<InterfaceC212706185t<E>> b;

    public abstract /* synthetic */ int count(Object obj);

    @Override // X.InterfaceC212708185v
    public abstract ImmutableSet<E> elementSet();

    public abstract InterfaceC212706185t<E> getEntry(int i);

    @Override // com.google.common.collect.ImmutableCollection
    public abstract Object writeReplace();

    public static <E> ImmutableMultiset<E> of() {
        return RegularImmutableMultiset.EMPTY;
    }

    public final class EntrySet extends ImmutableSet.Indexed<InterfaceC212706185t<E>> {
        public static final long serialVersionUID = 0;

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return ImmutableMultiset.this.isPartialView();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return new EntrySetSerializedForm(ImmutableMultiset.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ImmutableMultiset.this.elementSet().size();
        }

        @Override // com.google.common.collect.ImmutableSet.Indexed
        public InterfaceC212706185t<E> get(int i) {
            return ImmutableMultiset.this.getEntry(i);
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof InterfaceC212706185t)) {
                return false;
            }
            InterfaceC212706185t interfaceC212706185t = (InterfaceC212706185t) obj;
            if (interfaceC212706185t.getCount() <= 0 || ImmutableMultiset.this.count(interfaceC212706185t.getElement()) != interfaceC212706185t.getCount()) {
                return false;
            }
            return true;
        }

        public EntrySet(AnonymousClass1867 anonymousClass1867) {
        }
    }

    public static class EntrySetSerializedForm<E> implements Serializable {
        public final ImmutableMultiset<E> multiset;

        public Object readResolve() {
            return this.multiset.entrySet();
        }

        public EntrySetSerializedForm(ImmutableMultiset<E> immutableMultiset) {
            this.multiset = immutableMultiset;
        }
    }

    public static <E> AnonymousClass1866<E> builder() {
        return new AnonymousClass1866<>(4);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.a;
        if (immutableList == null) {
            ImmutableList<E> immutableListAsList = super.asList();
            this.a = immutableListAsList;
            return immutableListAsList;
        }
        return immutableList;
    }

    @Override // java.util.Collection
    public int hashCode() {
        return AnonymousClass1851.LIZIZ(entrySet());
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public AnonymousClass1869<E> iterator() {
        final AnonymousClass1869<InterfaceC212706185t<E>> it = entrySet().iterator();
        return new AnonymousClass1869<E>() { // from class: X.1867
            public int a;
            public E b;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                if (this.a <= 0 && !it.hasNext()) {
                    return false;
                }
                return true;
            }

            @Override // java.util.Iterator
            public final E next() {
                if (this.a <= 0) {
                    InterfaceC212706185t interfaceC212706185t = (InterfaceC212706185t) it.next();
                    this.b = (E) interfaceC212706185t.getElement();
                    this.a = interfaceC212706185t.getCount();
                }
                this.a--;
                return this.b;
            }
        };
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // X.InterfaceC212708185v
    public ImmutableSet<InterfaceC212706185t<E>> entrySet() {
        ImmutableSet<InterfaceC212706185t<E>> entrySet = this.b;
        if (entrySet == null) {
            if (isEmpty()) {
                entrySet = ImmutableSet.of();
            } else {
                entrySet = new EntrySet(null);
            }
            this.b = entrySet;
        }
        return entrySet;
    }

    public static <E> ImmutableMultiset<E> copyOf(E[] eArr) {
        return LIZ(eArr);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return Multisets.LIZ(this, obj);
    }

    public static <E> ImmutableMultiset<E> LIZ(E... eArr) {
        AnonymousClass1866 anonymousClass1866 = new AnonymousClass1866(4);
        anonymousClass1866.LIZLLL(eArr);
        return anonymousClass1866.LJFF();
    }

    public static <E> ImmutableMultiset<E> of(E e) {
        return LIZ(e);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        if (count(obj) > 0) {
            return true;
        }
        return false;
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterator<? extends E> it) {
        AnonymousClass1866 anonymousClass1866 = new AnonymousClass1866(4);
        while (it.hasNext()) {
            anonymousClass1866.LIZIZ(it.next());
        }
        return anonymousClass1866.LJFF();
    }

    public static <E> ImmutableMultiset<E> copyFromEntries(Collection<? extends InterfaceC212706185t<? extends E>> collection) {
        AnonymousClass1866 anonymousClass1866 = new AnonymousClass1866(collection.size());
        for (InterfaceC212706185t<? extends E> interfaceC212706185t : collection) {
            anonymousClass1866.LJ(interfaceC212706185t.getCount(), interfaceC212706185t.getElement());
        }
        return anonymousClass1866.LJFF();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008a A[LOOP:1: B:28:0x0084->B:30:0x008a, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <E> com.google.common.collect.ImmutableMultiset<E> copyOf(java.lang.Iterable<? extends E> r5) {
        /*
            boolean r0 = r5 instanceof com.google.common.collect.ImmutableMultiset
            if (r0 == 0) goto Le
            r1 = r5
            com.google.common.collect.ImmutableMultiset r1 = (com.google.common.collect.ImmutableMultiset) r1
            boolean r0 = r1.isPartialView()
            if (r0 != 0) goto Le
            return r1
        Le:
            X.1866 r3 = new X.1866
            boolean r1 = r5 instanceof X.InterfaceC212708185v
            if (r1 == 0) goto L66
            r0 = r5
            X.185v r0 = (X.InterfaceC212708185v) r0
            java.util.Set r0 = r0.elementSet()
            int r0 = r0.size()
        L1f:
            r3.<init>(r0)
            if (r1 == 0) goto L9c
            X.185v r5 = (X.InterfaceC212708185v) r5
            boolean r0 = r5 instanceof com.google.common.collect.RegularImmutableMultiset
            if (r0 == 0) goto L5c
            r0 = r5
            com.google.common.collect.RegularImmutableMultiset r0 = (com.google.common.collect.RegularImmutableMultiset) r0
            X.1862<E> r4 = r0.contents
        L2f:
            if (r4 == 0) goto L69
            X.1862<E> r2 = r3.LIZ
            int r1 = r2.LIZJ
            int r0 = r4.LIZJ
            int r0 = java.lang.Math.max(r1, r0)
            r2.LIZ(r0)
            int r0 = r4.LIZJ
            if (r0 == 0) goto Lae
            r2 = 0
        L43:
            int r0 = r4.LIZJ
            com.google.common.base.Preconditions.checkElementIndex(r2, r0)
            java.lang.Object[] r0 = r4.LIZ
            r1 = r0[r2]
            int r0 = r4.LIZIZ(r2)
            r3.LJ(r0, r1)
            int r2 = r2 + 1
            int r0 = r4.LIZJ
            if (r2 >= r0) goto Lae
            if (r2 < 0) goto Lae
            goto L43
        L5c:
            boolean r0 = r5 instanceof com.google.common.collect.AbstractMapBasedMultiset
            if (r0 == 0) goto L69
            r0 = r5
            com.google.common.collect.AbstractMapBasedMultiset r0 = (com.google.common.collect.AbstractMapBasedMultiset) r0
            X.1862<E> r4 = r0.backingMap
            goto L2f
        L66:
            r0 = 11
            goto L1f
        L69:
            java.util.Set r0 = r5.entrySet()
            X.1862<E> r2 = r3.LIZ
            int r1 = r2.LIZJ
            int r0 = r0.size()
            int r0 = java.lang.Math.max(r1, r0)
            r2.LIZ(r0)
            java.util.Set r0 = r5.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L84:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lae
            java.lang.Object r0 = r2.next()
            X.185t r0 = (X.InterfaceC212706185t) r0
            java.lang.Object r1 = r0.getElement()
            int r0 = r0.getCount()
            r3.LJ(r0, r1)
            goto L84
        L9c:
            java.util.Iterator r1 = r5.iterator()
        La0:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lae
            java.lang.Object r0 = r1.next()
            r3.LIZJ(r0)
            goto La0
        Lae:
            com.google.common.collect.ImmutableMultiset r0 = r3.LJFF()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.ImmutableMultiset.copyOf(java.lang.Iterable):com.google.common.collect.ImmutableMultiset");
    }

    @Override // X.InterfaceC212708185v
    public final int add(E e, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // X.InterfaceC212708185v
    public final int remove(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // X.InterfaceC212708185v
    public final int setCount(E e, int i) {
        throw new UnsupportedOperationException();
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2) {
        return LIZ(e, e2);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] objArr, int i) {
        AnonymousClass1869<InterfaceC212706185t<E>> it = entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC212706185t<E> next = it.next();
            Arrays.fill(objArr, i, next.getCount() + i, next.getElement());
            i += next.getCount();
        }
        return i;
    }

    @Override // X.InterfaceC212708185v
    public final boolean setCount(E e, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3) {
        return LIZ(e, e2, e3);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4) {
        return LIZ(e, e2, e3, e4);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4, E e5) {
        return LIZ(e, e2, e3, e4, e5);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        AnonymousClass1866 anonymousClass1866 = new AnonymousClass1866(4);
        anonymousClass1866.LJ(1, e);
        anonymousClass1866.LIZJ(e2);
        anonymousClass1866.LIZJ(e3);
        anonymousClass1866.LIZJ(e4);
        anonymousClass1866.LIZJ(e5);
        anonymousClass1866.LIZJ(e6);
        anonymousClass1866.LIZLLL(eArr);
        return anonymousClass1866.LJFF();
    }
}
