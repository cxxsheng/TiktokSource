package org.eclipse.mat.collect;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes49.dex */
public final class HashMapLongObject<E> implements Serializable {
    public static final long serialVersionUID = 1;
    public int capacity;
    public long[] keys;
    public int limit;
    public int size;
    public int step;
    public boolean[] used;
    public E[] values;

    public interface Entry<E> {
        long getKey();

        E getValue();
    }

    private int hash(long j) {
        return (int) (j & 2147483647L);
    }

    public int size() {
        return this.size;
    }

    /* renamed from: org.eclipse.mat.collect.HashMapLongObject$3, reason: invalid class name */
    public class AnonymousClass3 implements Iterator<Entry<E>> {
        public int i = -1;
        public int n;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.n < HashMapLongObject.this.size) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public Entry<E> next() {
            int i;
            boolean[] zArr;
            do {
                i = this.i + 1;
                this.i = i;
                zArr = HashMapLongObject.this.used;
                if (i >= zArr.length) {
                    throw new NoSuchElementException();
                }
            } while (!zArr[i]);
            this.n++;
            return new Entry<E>() { // from class: org.eclipse.mat.collect.HashMapLongObject.3.1
                @Override // org.eclipse.mat.collect.HashMapLongObject.Entry
                public long getKey() {
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    return HashMapLongObject.this.keys[anonymousClass3.i];
                }

                @Override // org.eclipse.mat.collect.HashMapLongObject.Entry
                public E getValue() {
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    return HashMapLongObject.this.values[anonymousClass3.i];
                }
            };
        }

        public AnonymousClass3() {
        }
    }

    public Iterator<Entry<E>> entries() {
        return new AnonymousClass3();
    }

    public IteratorLong keys() {
        return new IteratorLong() { // from class: org.eclipse.mat.collect.HashMapLongObject.1
            public int i = -1;
            public int n;

            @Override // org.eclipse.mat.collect.IteratorLong
            public boolean hasNext() {
                if (this.n < HashMapLongObject.this.size) {
                    return true;
                }
                return false;
            }

            @Override // org.eclipse.mat.collect.IteratorLong
            public long next() {
                int i;
                HashMapLongObject hashMapLongObject;
                boolean[] zArr;
                do {
                    i = this.i + 1;
                    this.i = i;
                    hashMapLongObject = HashMapLongObject.this;
                    zArr = hashMapLongObject.used;
                    if (i >= zArr.length) {
                        throw new NoSuchElementException();
                    }
                } while (!zArr[i]);
                this.n++;
                return hashMapLongObject.keys[i];
            }
        };
    }

    public Iterator<E> values() {
        return new Iterator<E>() { // from class: org.eclipse.mat.collect.HashMapLongObject.2
            public int i = -1;
            public int n;

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.n < HashMapLongObject.this.size) {
                    return true;
                }
                return false;
            }

            @Override // java.util.Iterator
            public E next() {
                int i;
                HashMapLongObject hashMapLongObject;
                boolean[] zArr;
                do {
                    i = this.i + 1;
                    this.i = i;
                    hashMapLongObject = HashMapLongObject.this;
                    zArr = hashMapLongObject.used;
                    if (i >= zArr.length) {
                        throw new NoSuchElementException();
                    }
                } while (!zArr[i]);
                this.n++;
                return hashMapLongObject.values[i];
            }
        };
    }

    public HashMapLongObject() {
        this(10);
    }

    public void clear() {
        this.size = 0;
        this.used = new boolean[this.capacity];
    }

    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public long[] getAllKeys() {
        long[] jArr = new long[this.size];
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean[] zArr = this.used;
            if (i < zArr.length) {
                if (zArr[i]) {
                    jArr[i2] = this.keys[i];
                    i2++;
                }
                i++;
            } else {
                return jArr;
            }
        }
    }

    public Object[] getAllValues() {
        Object[] objArr = new Object[this.size];
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean[] zArr = this.used;
            if (i < zArr.length) {
                if (zArr[i]) {
                    objArr[i2] = this.values[i];
                    i2++;
                }
                i++;
            } else {
                return objArr;
            }
        }
    }

    public HashMapLongObject(int i) {
        init(i);
    }

    public boolean containsKey(long j) {
        int iHash = hash(j);
        int i = this.capacity;
        while (true) {
            int i2 = iHash % i;
            if (this.used[i2]) {
                if (this.keys[i2] == j) {
                    return true;
                }
                iHash = i2 + this.step;
                i = this.capacity;
            } else {
                return false;
            }
        }
    }

    private void init(int i) {
        this.capacity = PrimeFinder.findNextPrime(i);
        this.step = Math.max(1, PrimeFinder.findPrevPrime(i / 3));
        this.limit = (int) (this.capacity * 0.75d);
        clear();
        int i2 = this.capacity;
        this.keys = new long[i2];
        this.values = (E[]) new Object[i2];
    }

    private void resize(int i) {
        int i2;
        boolean[] zArr;
        int i3 = this.size;
        boolean[] zArr2 = this.used;
        long[] jArr = this.keys;
        E[] eArr = this.values;
        init(i);
        for (int i4 = 0; i4 < zArr2.length; i4++) {
            if (zArr2[i4]) {
                long j = jArr[i4];
                int iHash = hash(j);
                int i5 = this.capacity;
                while (true) {
                    i2 = iHash % i5;
                    zArr = this.used;
                    if (!zArr[i2]) {
                        break;
                    }
                    iHash = i2 + this.step;
                    i5 = this.capacity;
                }
                zArr[i2] = true;
                this.keys[i2] = j;
                this.values[i2] = eArr[i4];
            }
        }
        this.size = i3;
    }

    public E get(long j) {
        int iHash = hash(j);
        int i = this.capacity;
        while (true) {
            int i2 = iHash % i;
            if (this.used[i2]) {
                if (this.keys[i2] == j) {
                    return this.values[i2];
                }
                iHash = i2 + this.step;
                i = this.capacity;
            } else {
                return null;
            }
        }
    }

    public <T> T[] getAllValues(T[] tArr) {
        if (tArr.length < this.size) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.size));
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean[] zArr = this.used;
            if (i >= zArr.length) {
                break;
            }
            if (zArr[i]) {
                tArr[i2] = this.values[i];
                i2++;
            }
            i++;
        }
        int length = tArr.length;
        int i3 = this.size;
        if (length > i3) {
            tArr[i3] = null;
        }
        return tArr;
    }

    public E remove(long j) {
        int i;
        boolean[] zArr;
        int iHash = hash(j);
        int i2 = this.capacity;
        while (true) {
            int i3 = iHash % i2;
            boolean[] zArr2 = this.used;
            if (zArr2[i3]) {
                if (this.keys[i3] == j) {
                    E e = this.values[i3];
                    zArr2[i3] = false;
                    this.size--;
                    int i4 = i3 + this.step;
                    int i5 = this.capacity;
                    while (true) {
                        int i6 = i4 % i5;
                        boolean[] zArr3 = this.used;
                        if (zArr3[i6]) {
                            long j2 = this.keys[i6];
                            zArr3[i6] = false;
                            int iHash2 = hash(j2);
                            int i7 = this.capacity;
                            while (true) {
                                i = iHash2 % i7;
                                zArr = this.used;
                                if (zArr[i]) {
                                    iHash2 = i + this.step;
                                    i7 = this.capacity;
                                }
                            }
                            zArr[i] = true;
                            this.keys[i] = j2;
                            E[] eArr = this.values;
                            eArr[i] = eArr[i6];
                            i4 = i6 + this.step;
                            i5 = this.capacity;
                        } else {
                            return e;
                        }
                    }
                } else {
                    iHash = i3 + this.step;
                    i2 = this.capacity;
                }
            } else {
                return null;
            }
        }
    }

    public E put(long j, E e) {
        if (this.size == this.limit) {
            resize(this.capacity << 1);
        }
        int iHash = hash(j);
        int i = this.capacity;
        while (true) {
            int i2 = iHash % i;
            boolean[] zArr = this.used;
            if (zArr[i2]) {
                if (this.keys[i2] == j) {
                    E[] eArr = this.values;
                    E e2 = eArr[i2];
                    eArr[i2] = e;
                    return e2;
                }
                iHash = i2 + this.step;
                i = this.capacity;
            } else {
                zArr[i2] = true;
                this.keys[i2] = j;
                this.values[i2] = e;
                this.size++;
                return null;
            }
        }
    }
}
