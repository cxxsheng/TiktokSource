package com.google.common.collect;

import X.AbstractC212711185y;
import X.AnonymousClass1862;
import X.C185E;
import X.C186R;
import X.InterfaceC212706185t;
import X.InterfaceC212708185v;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes39.dex */
public abstract class AbstractMapBasedMultiset<E> extends AbstractC212711185y<E> implements Serializable {
    public static final long serialVersionUID = 0;
    public transient AnonymousClass1862<E> backingMap;
    public transient long size;

    public abstract void init(int i);

    @Override // X.AbstractC212711185y
    public final int distinctElements() {
        return this.backingMap.LIZJ;
    }

    @Override // X.AbstractC212711185y
    public final Iterator<E> elementIterator() {
        return new AbstractMapBasedMultiset<E>.c<E>() { // from class: X.1864
            {
                super();
            }

            @Override // com.google.common.collect.AbstractMapBasedMultiset.c
            public final E LIZ(int i) {
                AnonymousClass1862<E> anonymousClass1862 = this.e.backingMap;
                Preconditions.checkElementIndex(i, anonymousClass1862.LIZJ);
                return (E) anonymousClass1862.LIZ[i];
            }
        };
    }

    @Override // X.AbstractC212711185y
    public final Iterator<InterfaceC212706185t<E>> entryIterator() {
        return new AbstractMapBasedMultiset<E>.c<InterfaceC212706185t<E>>() { // from class: X.1863
            {
                super();
            }

            @Override // com.google.common.collect.AbstractMapBasedMultiset.c
            public final Object LIZ(int i) {
                AnonymousClass1862<E> anonymousClass1862 = this.e.backingMap;
                Preconditions.checkElementIndex(i, anonymousClass1862.LIZJ);
                return new AnonymousClass1861(anonymousClass1862, i);
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, X.InterfaceC212708185v
    public final int size() {
        return Ints.LIZ(this.size);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        final Iterator<InterfaceC212706185t<E>> it = entrySet().iterator();
        return new Iterator<E>(this, it) { // from class: X.185u
            public final InterfaceC212708185v<E> a;
            public final Iterator<InterfaceC212706185t<E>> b;
            public InterfaceC212706185t<E> c;
            public int d;
            public int e;
            public boolean f;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                if (this.d <= 0 && !this.b.hasNext()) {
                    return false;
                }
                return true;
            }

            @Override // java.util.Iterator
            public final E next() {
                if (hasNext()) {
                    if (this.d == 0) {
                        InterfaceC212706185t<E> next = this.b.next();
                        this.c = next;
                        int count = next.getCount();
                        this.d = count;
                        this.e = count;
                    }
                    this.d--;
                    this.f = true;
                    return this.c.getElement();
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public final void remove() {
                C185E.LIZJ(this.f);
                if (this.e == 1) {
                    this.b.remove();
                } else {
                    this.a.remove(this.c.getElement());
                }
                this.e--;
                this.f = false;
            }

            {
                this.a = this;
                this.b = it;
            }
        };
    }

    public abstract class c<T> implements Iterator<T> {
        public int a;
        public int b;
        public int c;

        public abstract T LIZ(int i);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (AbstractMapBasedMultiset.this.backingMap.LIZLLL == this.c) {
                if (this.a >= 0) {
                    return true;
                }
                return false;
            }
            throw new ConcurrentModificationException();
        }

        @Override // java.util.Iterator
        public final T next() {
            if (hasNext()) {
                T tLIZ = LIZ(this.a);
                int i = this.a;
                this.b = i;
                int i2 = i + 1;
                if (i2 >= AbstractMapBasedMultiset.this.backingMap.LIZJ) {
                    i2 = -1;
                }
                this.a = i2;
                return tLIZ;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            boolean z;
            if (AbstractMapBasedMultiset.this.backingMap.LIZLLL == this.c) {
                if (this.b != -1) {
                    z = true;
                } else {
                    z = false;
                }
                C185E.LIZJ(z);
                AbstractMapBasedMultiset.this.size -= r4.backingMap.LJI(this.b);
                AnonymousClass1862<E> anonymousClass1862 = AbstractMapBasedMultiset.this.backingMap;
                int i = this.a;
                anonymousClass1862.getClass();
                this.a = i - 1;
                this.b = -1;
                this.c = AbstractMapBasedMultiset.this.backingMap.LIZLLL;
                return;
            }
            throw new ConcurrentModificationException();
        }

        public c() {
            int i;
            AnonymousClass1862<E> anonymousClass1862 = AbstractMapBasedMultiset.this.backingMap;
            if (anonymousClass1862.LIZJ == 0) {
                i = -1;
            } else {
                i = 0;
            }
            this.a = i;
            this.b = -1;
            this.c = anonymousClass1862.LIZLLL;
        }
    }

    @Override // X.AbstractC212711185y, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        AnonymousClass1862<E> anonymousClass1862 = this.backingMap;
        anonymousClass1862.LIZLLL++;
        Arrays.fill(anonymousClass1862.LIZ, 0, anonymousClass1862.LIZJ, (Object) null);
        Arrays.fill(anonymousClass1862.LIZIZ, 0, anonymousClass1862.LIZJ, 0);
        Arrays.fill(anonymousClass1862.LJ, -1);
        Arrays.fill(anonymousClass1862.LJFF, -1L);
        anonymousClass1862.LIZJ = 0;
        this.size = 0L;
    }

    public AbstractMapBasedMultiset(int i) {
        init(i);
    }

    @Override // X.InterfaceC212708185v
    public final int count(Object obj) {
        AnonymousClass1862<E> anonymousClass1862 = this.backingMap;
        int iLIZJ = anonymousClass1862.LIZJ(obj);
        if (iLIZJ == -1) {
            return 0;
        }
        return anonymousClass1862.LIZIZ[iLIZJ];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        init(3);
        for (int i2 = 0; i2 < i; i2++) {
            add(objectInputStream.readObject(), objectInputStream.readInt());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(entrySet().size());
        for (InterfaceC212706185t<E> interfaceC212706185t : entrySet()) {
            objectOutputStream.writeObject(interfaceC212706185t.getElement());
            objectOutputStream.writeInt(interfaceC212706185t.getCount());
        }
    }

    public void addTo(InterfaceC212708185v<? super E> interfaceC212708185v) {
        Preconditions.checkNotNull(interfaceC212708185v);
        if (this.backingMap.LIZJ != 0) {
            int i = 0;
            do {
                AnonymousClass1862<E> anonymousClass1862 = this.backingMap;
                Preconditions.checkElementIndex(i, anonymousClass1862.LIZJ);
                interfaceC212708185v.add(anonymousClass1862.LIZ[i], this.backingMap.LIZIZ(i));
                i++;
                if (i >= this.backingMap.LIZJ) {
                    return;
                }
            } while (i >= 0);
        }
    }

    @Override // X.AbstractC212711185y, X.InterfaceC212708185v
    public final int remove(Object obj, int i) {
        boolean z;
        if (i == 0) {
            return count(obj);
        }
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z, "occurrences cannot be negative: %s", i);
        int iLIZJ = this.backingMap.LIZJ(obj);
        if (iLIZJ == -1) {
            return 0;
        }
        int iLIZIZ = this.backingMap.LIZIZ(iLIZJ);
        if (iLIZIZ > i) {
            AnonymousClass1862<E> anonymousClass1862 = this.backingMap;
            Preconditions.checkElementIndex(iLIZJ, anonymousClass1862.LIZJ);
            anonymousClass1862.LIZIZ[iLIZJ] = iLIZIZ - i;
        } else {
            this.backingMap.LJI(iLIZJ);
            i = iLIZIZ;
        }
        this.size -= i;
        return iLIZIZ;
    }

    @Override // X.AbstractC212711185y, X.InterfaceC212708185v
    public final int setCount(E e, int i) {
        int iLJ;
        C185E.LIZIZ(i, "count");
        AnonymousClass1862<E> anonymousClass1862 = this.backingMap;
        if (i == 0) {
            anonymousClass1862.getClass();
            iLJ = anonymousClass1862.LJFF(e, C186R.LIZJ(e));
        } else {
            iLJ = anonymousClass1862.LJ(i, e);
        }
        this.size += i - iLJ;
        return iLJ;
    }

    @Override // X.AbstractC212711185y, X.InterfaceC212708185v
    public final int add(E e, int i) {
        boolean z;
        if (i == 0) {
            return count(e);
        }
        boolean z2 = true;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z, "occurrences cannot be negative: %s", i);
        int iLIZJ = this.backingMap.LIZJ(e);
        if (iLIZJ == -1) {
            this.backingMap.LJ(i, e);
            this.size += i;
            return 0;
        }
        int iLIZIZ = this.backingMap.LIZIZ(iLIZJ);
        long j = i;
        long j2 = iLIZIZ + j;
        if (j2 > 2147483647L) {
            z2 = false;
        }
        Preconditions.checkArgument(z2, "too many occurrences: %s", j2);
        AnonymousClass1862<E> anonymousClass1862 = this.backingMap;
        Preconditions.checkElementIndex(iLIZJ, anonymousClass1862.LIZJ);
        anonymousClass1862.LIZIZ[iLIZJ] = (int) j2;
        this.size += j;
        return iLIZIZ;
    }

    @Override // X.AbstractC212711185y, X.InterfaceC212708185v
    public final boolean setCount(E e, int i, int i2) {
        C185E.LIZIZ(i, "oldCount");
        C185E.LIZIZ(i2, "newCount");
        int iLIZJ = this.backingMap.LIZJ(e);
        if (iLIZJ == -1) {
            if (i != 0) {
                return false;
            }
            if (i2 > 0) {
                this.backingMap.LJ(i2, e);
                this.size += i2;
            }
            return true;
        }
        if (this.backingMap.LIZIZ(iLIZJ) != i) {
            return false;
        }
        if (i2 == 0) {
            this.backingMap.LJI(iLIZJ);
            this.size -= i;
            return true;
        }
        AnonymousClass1862<E> anonymousClass1862 = this.backingMap;
        Preconditions.checkElementIndex(iLIZJ, anonymousClass1862.LIZJ);
        anonymousClass1862.LIZIZ[iLIZJ] = i2;
        this.size += i2 - i;
        return true;
    }
}
