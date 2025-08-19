package com.google.common.collect;

import X.C185E;
import X.C186R;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes49.dex */
public class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {
    public transient int[] a;
    public transient int b;
    public transient Set<K> c;
    public transient Set<Map.Entry<K, V>> d;
    public transient Collection<V> e;
    public transient long[] entries;
    public transient Object[] keys;
    public transient float loadFactor;
    public transient int modCount;
    public transient int size;
    public transient Object[] values;

    public void accessEntry(int i) {
    }

    public int adjustAfterRemove(int i, int i2) {
        return i - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public abstract class e<T> implements Iterator<T> {
        public int a;
        public int b;
        public int c = -1;

        public abstract T LIZ(int i);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.b >= 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (CompactHashMap.this.modCount == this.a) {
                if (hasNext()) {
                    int i = this.b;
                    this.c = i;
                    T tLIZ = LIZ(i);
                    this.b = CompactHashMap.this.getSuccessor(this.b);
                    return tLIZ;
                }
                throw new NoSuchElementException();
            }
            throw new ConcurrentModificationException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            boolean z;
            if (CompactHashMap.this.modCount == this.a) {
                if (this.c >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                C185E.LIZJ(z);
                this.a++;
                CompactHashMap.this.removeEntry(this.c);
                this.b = CompactHashMap.this.adjustAfterRemove(this.b, this.c);
                this.c = -1;
                return;
            }
            throw new ConcurrentModificationException();
        }

        public e() {
            this.a = CompactHashMap.this.modCount;
            this.b = CompactHashMap.this.firstEntryIndex();
        }
    }

    public static <K, V> CompactHashMap<K, V> create() {
        return new CompactHashMap<>();
    }

    public Set<Map.Entry<K, V>> createEntrySet() {
        return new AbstractSet<Map.Entry<K, V>>() { // from class: X.1I4g
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final void clear() {
                this.a.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public final Iterator<Map.Entry<K, V>> iterator() {
                return this.a.entrySetIterator();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final int size() {
                return this.a.size;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                int iIndexOf = this.a.indexOf(entry.getKey());
                if (iIndexOf == -1 || !Objects.equal(this.a.values[iIndexOf], entry.getValue())) {
                    return false;
                }
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean remove(Object obj) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iIndexOf = this.a.indexOf(entry.getKey());
                    if (iIndexOf != -1 && Objects.equal(this.a.values[iIndexOf], entry.getValue())) {
                        this.a.removeEntry(iIndexOf);
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    public Set<K> createKeySet() {
        return new AbstractSet<K>() { // from class: X.1I4h
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final void clear() {
                this.a.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public final Iterator<K> iterator() {
                return this.a.keySetIterator();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final int size() {
                return this.a.size;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean contains(Object obj) {
                return this.a.containsKey(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean remove(Object obj) {
                int iIndexOf = this.a.indexOf(obj);
                if (iIndexOf == -1) {
                    return false;
                }
                this.a.removeEntry(iIndexOf);
                return true;
            }
        };
    }

    public Collection<V> createValues() {
        return new AbstractCollection<V>() { // from class: X.1I4f
            @Override // java.util.AbstractCollection, java.util.Collection
            public final void clear() {
                this.a.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
            public final Iterator<V> iterator() {
                return this.a.valuesIterator();
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public final int size() {
                return this.a.size;
            }
        };
    }

    public Iterator<Map.Entry<K, V>> entrySetIterator() {
        return new CompactHashMap<K, V>.e<Map.Entry<K, V>>() { // from class: X.1I4j
            {
                super();
            }

            @Override // com.google.common.collect.CompactHashMap.e
            public final Object LIZ(int i) {
                return new AnonymousClass1854<K, V>(i) { // from class: X.1I4i
                    public final K a;
                    public int b;

                    @Override // X.AnonymousClass1854, java.util.Map.Entry
                    public final K getKey() {
                        return this.a;
                    }

                    @Override // X.AnonymousClass1854, java.util.Map.Entry
                    public final V getValue() {
                        LIZ();
                        int i2 = this.b;
                        if (i2 == -1) {
                            return null;
                        }
                        return (V) this.c.values[i2];
                    }

                    public final void LIZ() {
                        int i2 = this.b;
                        if (i2 == -1 || i2 >= this.c.size() || !Objects.equal(this.a, this.c.keys[this.b])) {
                            this.b = this.c.indexOf(this.a);
                        }
                    }

                    @Override // X.AnonymousClass1854, java.util.Map.Entry
                    public final V setValue(V v) {
                        LIZ();
                        int i2 = this.b;
                        if (i2 == -1) {
                            this.c.put(this.a, v);
                            return null;
                        }
                        Object[] objArr = this.c.values;
                        V v2 = (V) objArr[i2];
                        objArr[i2] = v;
                        return v2;
                    }

                    {
                        this.a = (K) this.c.keys[i];
                        this.b = i;
                    }
                };
            }
        };
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        if (this.size == 0) {
            return true;
        }
        return false;
    }

    public Iterator<K> keySetIterator() {
        return new CompactHashMap<K, V>.e<K>() { // from class: X.1I4l
            {
                super();
            }

            @Override // com.google.common.collect.CompactHashMap.e
            public final K LIZ(int i) {
                return (K) this.e.keys[i];
            }
        };
    }

    public Iterator<V> valuesIterator() {
        return new CompactHashMap<K, V>.e<V>() { // from class: X.1I4k
            {
                super();
            }

            @Override // com.google.common.collect.CompactHashMap.e
            public final V LIZ(int i) {
                return (V) this.e.values[i];
            }
        };
    }

    public CompactHashMap() {
        init(3, 1.0f);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.d;
        if (set == null) {
            Set<Map.Entry<K, V>> setCreateEntrySet = createEntrySet();
            this.d = setCreateEntrySet;
            return setCreateEntrySet;
        }
        return set;
    }

    public int firstEntryIndex() {
        if (isEmpty()) {
            return -1;
        }
        return 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.c;
        if (set == null) {
            Set<K> setCreateKeySet = createKeySet();
            this.c = setCreateKeySet;
            return setCreateKeySet;
        }
        return set;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.e;
        if (collection == null) {
            Collection<V> collectionCreateValues = createValues();
            this.e = collectionCreateValues;
            return collectionCreateValues;
        }
        return collection;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.modCount++;
        Arrays.fill(this.keys, 0, this.size, (Object) null);
        Arrays.fill(this.values, 0, this.size, (Object) null);
        Arrays.fill(this.a, -1);
        Arrays.fill(this.entries, -1L);
        this.size = 0;
    }

    public void trimToSize() {
        int i = this.size;
        if (i < this.entries.length) {
            resizeEntries(i);
        }
        int iMax = Math.max(1, Integer.highestOneBit((int) (i / this.loadFactor)));
        if (iMax < 1073741824 && i / iMax > this.loadFactor) {
            iMax <<= 1;
        }
        if (iMax < this.a.length) {
            LIZIZ(iMax);
        }
    }

    public CompactHashMap(int i) {
        this(i, 1.0f);
    }

    public static <K, V> CompactHashMap<K, V> createWithExpectedSize(int i) {
        return new CompactHashMap<>(i);
    }

    public int getSuccessor(int i) {
        int i2 = i + 1;
        if (i2 >= this.size) {
            return -1;
        }
        return i2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        return LIZ(obj, C186R.LIZJ(obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(3, 1.0f);
        int i = objectInputStream.readInt();
        while (true) {
            i--;
            if (i >= 0) {
                put(objectInputStream.readObject(), objectInputStream.readObject());
            } else {
                return;
            }
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.size);
        for (int i = 0; i < this.size; i++) {
            objectOutputStream.writeObject(this.keys[i]);
            objectOutputStream.writeObject(this.values[i]);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        for (int i = 0; i < this.size; i++) {
            if (Objects.equal(obj, this.values[i])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        int iIndexOf = indexOf(obj);
        accessEntry(iIndexOf);
        if (iIndexOf == -1) {
            return null;
        }
        return (V) this.values[iIndexOf];
    }

    public V removeEntry(int i) {
        return LIZ(this.keys[i], (int) (this.entries[i] >>> 32));
    }

    public int indexOf(Object obj) {
        int iLIZJ = C186R.LIZJ(obj);
        int i = this.a[(r1.length - 1) & iLIZJ];
        while (i != -1) {
            long j = this.entries[i];
            if (((int) (j >>> 32)) == iLIZJ && Objects.equal(obj, this.keys[i])) {
                return i;
            }
            i = (int) j;
        }
        return -1;
    }

    public void resizeEntries(int i) {
        this.keys = Arrays.copyOf(this.keys, i);
        this.values = Arrays.copyOf(this.values, i);
        long[] jArr = this.entries;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i);
        if (i > length) {
            Arrays.fill(jArrCopyOf, length, i, -1L);
        }
        this.entries = jArrCopyOf;
    }

    public final void LIZIZ(int i) {
        if (this.a.length >= 1073741824) {
            this.b = UserPublishActiveness.INVALID_VALUE;
            return;
        }
        int i2 = ((int) (i * this.loadFactor)) + 1;
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        long[] jArr = this.entries;
        int i3 = i - 1;
        for (int i4 = 0; i4 < this.size; i4++) {
            int i5 = (int) (jArr[i4] >>> 32);
            int i6 = i5 & i3;
            int i7 = iArr[i6];
            iArr[i6] = i4;
            jArr[i4] = (i5 << 32) | (i7 & 4294967295L);
        }
        this.b = i2;
        this.a = iArr;
    }

    public void moveLastEntry(int i) {
        int size = size() - 1;
        if (i < size) {
            Object[] objArr = this.keys;
            objArr[i] = objArr[size];
            Object[] objArr2 = this.values;
            objArr2[i] = objArr2[size];
            objArr[size] = null;
            objArr2[size] = null;
            long[] jArr = this.entries;
            long j = jArr[size];
            jArr[i] = j;
            jArr[size] = -1;
            int[] iArr = this.a;
            int length = ((int) (j >>> 32)) & (iArr.length - 1);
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
            this.keys[i] = null;
            this.values[i] = null;
            this.entries[i] = -1;
        }
    }

    public CompactHashMap(int i, float f) {
        init(i, f);
    }

    public final V LIZ(Object obj, int i) {
        int length = (r1.length - 1) & i;
        int i2 = this.a[length];
        if (i2 == -1) {
            return null;
        }
        int i3 = -1;
        while (true) {
            if (((int) (this.entries[i2] >>> 32)) == i && Objects.equal(obj, this.keys[i2])) {
                V v = (V) this.values[i2];
                if (i3 == -1) {
                    this.a[length] = (int) this.entries[i2];
                } else {
                    long[] jArr = this.entries;
                    jArr[i3] = (jArr[i3] & (-4294967296L)) | (4294967295L & ((int) jArr[i2]));
                }
                moveLastEntry(i2);
                this.size--;
                this.modCount++;
                return v;
            }
            int i4 = (int) this.entries[i2];
            if (i4 == -1) {
                return null;
            }
            i3 = i2;
            i2 = i4;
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
        this.keys = new Object[i];
        this.values = new Object[i];
        long[] jArr = new long[i];
        Arrays.fill(jArr, -1L);
        this.entries = jArr;
        this.b = Math.max(1, (int) (iLIZ * f));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        long[] jArr = this.entries;
        Object[] objArr = this.keys;
        Object[] objArr2 = this.values;
        int iLIZJ = C186R.LIZJ(k);
        int[] iArr = this.a;
        int length = (iArr.length - 1) & iLIZJ;
        int i = this.size;
        int i2 = iArr[length];
        if (i2 == -1) {
            iArr[length] = i;
        } else {
            while (true) {
                long j = jArr[i2];
                if (((int) (j >>> 32)) == iLIZJ && Objects.equal(k, objArr[i2])) {
                    V v2 = (V) objArr2[i2];
                    objArr2[i2] = v;
                    accessEntry(i2);
                    return v2;
                }
                int i3 = (int) j;
                if (i3 == -1) {
                    jArr[i2] = ((-4294967296L) & j) | (4294967295L & i);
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
            insertEntry(i, k, v, iLIZJ);
            this.size = i5;
            if (i >= this.b) {
                LIZIZ(this.a.length * 2);
            }
            this.modCount++;
            return null;
        }
        throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
    }

    public void insertEntry(int i, K k, V v, int i2) {
        this.entries[i] = (i2 << 32) | 4294967295L;
        this.keys[i] = k;
        this.values[i] = v;
    }
}
