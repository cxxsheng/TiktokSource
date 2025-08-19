package com.google.common.collect;

import X.C186R;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.CompactHashSet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes39.dex */
public class CompactHashSet<E> extends AbstractSet<E> implements Serializable {
    public transient int[] a;
    public transient int b;
    public transient int c;
    public transient Object[] elements;
    public transient long[] entries;
    public transient float loadFactor;
    public transient int modCount;

    public static int getHash(long j) {
        return (int) (j >>> 32);
    }

    public int adjustAfterRemove(int i, int i2) {
        return i - 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.c;
    }

    public static <E> CompactHashSet<E> create() {
        return new CompactHashSet<>();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        if (this.c == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return new Iterator<E>() { // from class: X.1865
            public int a;
            public int b;
            public int c = -1;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                if (this.b >= 0) {
                    return true;
                }
                return false;
            }

            @Override // java.util.Iterator
            public final E next() {
                if (this.d.modCount == this.a) {
                    if (hasNext()) {
                        int i = this.b;
                        this.c = i;
                        CompactHashSet compactHashSet = this.d;
                        E e = (E) compactHashSet.elements[i];
                        this.b = compactHashSet.getSuccessor(i);
                        return e;
                    }
                    throw new NoSuchElementException();
                }
                throw new ConcurrentModificationException();
            }

            @Override // java.util.Iterator
            public final void remove() {
                boolean z;
                if (this.d.modCount == this.a) {
                    if (this.c >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C185E.LIZJ(z);
                    this.a++;
                    CompactHashSet compactHashSet = this.d;
                    Object[] objArr = compactHashSet.elements;
                    int i = this.c;
                    compactHashSet.remove(objArr[i], CompactHashSet.getHash(compactHashSet.entries[i]));
                    this.b = this.d.adjustAfterRemove(this.b, this.c);
                    this.c = -1;
                    return;
                }
                throw new ConcurrentModificationException();
            }

            {
                this.a = this.d.modCount;
                this.b = this.d.firstEntryIndex();
            }
        };
    }

    public CompactHashSet() {
        init(3, 1.0f);
    }

    public int firstEntryIndex() {
        if (isEmpty()) {
            return -1;
        }
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return Arrays.copyOf(this.elements, this.c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.modCount++;
        Arrays.fill(this.elements, 0, this.c, (Object) null);
        Arrays.fill(this.a, -1);
        Arrays.fill(this.entries, -1L);
        this.c = 0;
    }

    public void trimToSize() {
        int i = this.c;
        if (i < this.entries.length) {
            resizeEntries(i);
        }
        int iMax = Math.max(1, Integer.highestOneBit((int) (i / this.loadFactor)));
        if (iMax < 1073741824 && i / iMax > this.loadFactor) {
            iMax <<= 1;
        }
        if (iMax < this.a.length) {
            LIZ(iMax);
        }
    }

    public static <E> CompactHashSet<E> createWithExpectedSize(int i) {
        return new CompactHashSet<>(i);
    }

    public int getSuccessor(int i) {
        int i2 = i + 1;
        if (i2 >= this.c) {
            return -1;
        }
        return i2;
    }

    public static <E> CompactHashSet<E> create(Collection<? extends E> collection) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(collection.size());
        compactHashSetCreateWithExpectedSize.addAll(collection);
        return compactHashSetCreateWithExpectedSize;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return remove(obj, C186R.LIZJ(obj));
    }

    public CompactHashSet(int i) {
        init(i, 1.0f);
    }

    public static <E> CompactHashSet<E> create(E... eArr) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(compactHashSetCreateWithExpectedSize, eArr);
        return compactHashSetCreateWithExpectedSize;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(3, 1.0f);
        int i = objectInputStream.readInt();
        while (true) {
            i--;
            if (i >= 0) {
                add(objectInputStream.readObject());
            } else {
                return;
            }
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.c);
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    public void resizeEntries(int i) {
        this.elements = Arrays.copyOf(this.elements, i);
        long[] jArr = this.entries;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i);
        if (i > length) {
            Arrays.fill(jArrCopyOf, length, i, -1L);
        }
        this.entries = jArrCopyOf;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        int iLIZJ = C186R.LIZJ(obj);
        int i = this.a[(r1.length - 1) & iLIZJ];
        while (i != -1) {
            long j = this.entries[i];
            if (getHash(j) == iLIZJ && Objects.equal(obj, this.elements[i])) {
                return true;
            }
            i = (int) j;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        Object[] objArr = this.elements;
        int i = this.c;
        Preconditions.checkPositionIndexes(0, i, objArr.length);
        if (tArr.length < i) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
        } else if (tArr.length > i) {
            tArr[i] = null;
        }
        System.arraycopy(objArr, 0, tArr, 0, i);
        return tArr;
    }

    public final void LIZ(int i) {
        if (this.a.length >= 1073741824) {
            this.b = UserPublishActiveness.INVALID_VALUE;
            return;
        }
        int i2 = ((int) (i * this.loadFactor)) + 1;
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        long[] jArr = this.entries;
        int i3 = i - 1;
        for (int i4 = 0; i4 < this.c; i4++) {
            int hash = getHash(jArr[i4]);
            int i5 = hash & i3;
            int i6 = iArr[i5];
            iArr[i5] = i4;
            jArr[i4] = (hash << 32) | (i6 & 4294967295L);
        }
        this.b = i2;
        this.a = iArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e) {
        long[] jArr = this.entries;
        Object[] objArr = this.elements;
        int iLIZJ = C186R.LIZJ(e);
        int[] iArr = this.a;
        int length = (iArr.length - 1) & iLIZJ;
        int i = this.c;
        int i2 = iArr[length];
        if (i2 == -1) {
            iArr[length] = i;
        } else {
            while (true) {
                long j = jArr[i2];
                if (getHash(j) == iLIZJ && Objects.equal(e, objArr[i2])) {
                    return false;
                }
                int i3 = (int) j;
                if (i3 == -1) {
                    jArr[i2] = (j & (-4294967296L)) | (4294967295L & i);
                    break;
                }
                i2 = i3;
            }
        }
        int i4 = UserPublishActiveness.INVALID_VALUE;
        if (i != Integer.MAX_VALUE) {
            int i5 = i + 1;
            int length2 = this.entries.length;
            if (i5 > length2) {
                int iMax = Math.max(1, length2 >>> 1) + length2;
                if (iMax >= 0) {
                    i4 = iMax;
                }
                if (i4 != length2) {
                    resizeEntries(i4);
                }
            }
            insertEntry(i, e, iLIZJ);
            this.c = i5;
            if (i >= this.b) {
                LIZ(this.a.length * 2);
            }
            this.modCount++;
            return true;
        }
        throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
    }

    public void moveEntry(int i) {
        int size = size() - 1;
        if (i < size) {
            Object[] objArr = this.elements;
            objArr[i] = objArr[size];
            objArr[size] = null;
            long[] jArr = this.entries;
            long j = jArr[size];
            jArr[i] = j;
            jArr[size] = -1;
            int hash = getHash(j);
            int[] iArr = this.a;
            int length = hash & (iArr.length - 1);
            int i2 = iArr[length];
            if (i2 == size) {
                iArr[length] = i;
                return;
            }
            while (true) {
                long[] jArr2 = this.entries;
                long j2 = jArr2[i2];
                int i3 = (int) j2;
                if (i3 == size) {
                    jArr2[i2] = (j2 & (-4294967296L)) | (4294967295L & i);
                    return;
                }
                i2 = i3;
            }
        } else {
            this.elements[i] = null;
            this.entries[i] = -1;
        }
    }

    public void init(int i, float f) {
        boolean z;
        boolean z2 = false;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z, "Initial capacity must be non-negative");
        if (f > 0.0f) {
            z2 = true;
        }
        Preconditions.checkArgument(z2, "Illegal load factor");
        int iLIZ = C186R.LIZ(f, i);
        int[] iArr = new int[iLIZ];
        Arrays.fill(iArr, -1);
        this.a = iArr;
        this.loadFactor = f;
        this.elements = new Object[i];
        long[] jArr = new long[i];
        Arrays.fill(jArr, -1L);
        this.entries = jArr;
        this.b = Math.max(1, (int) (iLIZ * f));
    }

    public boolean remove(Object obj, int i) {
        int length = (r1.length - 1) & i;
        int i2 = this.a[length];
        if (i2 == -1) {
            return false;
        }
        int i3 = -1;
        while (true) {
            if (getHash(this.entries[i2]) == i && Objects.equal(obj, this.elements[i2])) {
                if (i3 == -1) {
                    this.a[length] = (int) this.entries[i2];
                } else {
                    long[] jArr = this.entries;
                    jArr[i3] = (jArr[i3] & (-4294967296L)) | (4294967295L & ((int) jArr[i2]));
                }
                moveEntry(i2);
                this.c--;
                this.modCount++;
                return true;
            }
            int i4 = (int) this.entries[i2];
            if (i4 == -1) {
                return false;
            }
            i3 = i2;
            i2 = i4;
        }
    }

    public void insertEntry(int i, E e, int i2) {
        this.entries[i] = (i2 << 32) | 4294967295L;
        this.elements[i] = e;
    }
}
