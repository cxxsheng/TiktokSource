package com.google.common.collect;

import X.AbstractC2381561I4p;
import X.C185E;
import X.C185G;
import X.C186R;
import X.C2381531I4m;
import X.C2381551I4o;
import X.C2381591I4s;
import X.C2381601I4t;
import X.InterfaceC789350Ur4;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.HashBiMap;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* loaded from: classes49.dex */
public final class HashBiMap<K, V> extends AbstractMap<K, V> implements InterfaceC789350Ur4<K, V>, Serializable {
    public transient int[] a;
    public transient int[] b;
    public transient int[] c;
    public transient int[] d;
    public transient int e;
    public transient int[] f;
    public transient int firstInInsertionOrder;
    public transient C2381591I4s g;
    public transient C2381601I4t h;
    public transient C2381551I4o i;
    public transient InterfaceC789350Ur4<V, K> inverse;
    public transient K[] keys;
    public transient int modCount;
    public transient int[] nextInInsertionOrder;
    public transient int size;
    public transient V[] values;

    public static class Inverse<K, V> extends AbstractMap<V, K> implements InterfaceC789350Ur4<V, K>, Serializable {
        public transient C2381531I4m a;
        public final HashBiMap<K, V> forward;

        public InterfaceC789350Ur4<K, V> inverse() {
            return this.forward;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.forward.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<V> keySet() {
            return this.forward.values();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.forward.size;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<V, K>> entrySet() {
            C2381531I4m c2381531I4m = this.a;
            if (c2381531I4m == null) {
                final HashBiMap<K, V> hashBiMap = this.forward;
                AbstractC2381561I4p<K, V, Map.Entry<V, K>> abstractC2381561I4p = new AbstractC2381561I4p<K, V, Map.Entry<V, K>>(hashBiMap) { // from class: X.1I4m
                    @Override // X.AbstractC2381561I4p
                    public final Object LIZ(final int i) {
                        final HashBiMap<K, V> hashBiMap2 = this.a;
                        return new AnonymousClass1854<V, K>(hashBiMap2, i) { // from class: X.1I4n
                            public final HashBiMap<K, V> a;
                            public final V b;
                            public int c;

                            @Override // X.AnonymousClass1854, java.util.Map.Entry
                            public final V getKey() {
                                return this.b;
                            }

                            @Override // X.AnonymousClass1854, java.util.Map.Entry
                            public final K getValue() {
                                LIZ();
                                int i2 = this.c;
                                if (i2 == -1) {
                                    return null;
                                }
                                return this.a.keys[i2];
                            }

                            public final void LIZ() {
                                int i2 = this.c;
                                if (i2 != -1) {
                                    HashBiMap<K, V> hashBiMap3 = this.a;
                                    if (i2 <= hashBiMap3.size && Objects.equal(this.b, hashBiMap3.values[i2])) {
                                        return;
                                    }
                                }
                                this.c = this.a.findEntryByValue(this.b);
                            }

                            @Override // X.AnonymousClass1854, java.util.Map.Entry
                            public final K setValue(K k) {
                                LIZ();
                                int i2 = this.c;
                                if (i2 == -1) {
                                    return this.a.putInverse(this.b, k, false);
                                }
                                K k2 = this.a.keys[i2];
                                if (Objects.equal(k2, k)) {
                                    return k;
                                }
                                this.a.replaceKeyInEntry(this.c, k, false);
                                return k2;
                            }

                            {
                                this.a = hashBiMap2;
                                this.b = hashBiMap2.values[i];
                                this.c = i;
                            }
                        };
                    }

                    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public final boolean contains(Object obj) {
                        if (!(obj instanceof Map.Entry)) {
                            return false;
                        }
                        Map.Entry entry = (Map.Entry) obj;
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        int iFindEntryByValue = this.a.findEntryByValue(key);
                        if (iFindEntryByValue == -1 || !Objects.equal(this.a.keys[iFindEntryByValue], value)) {
                            return false;
                        }
                        return true;
                    }

                    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public final boolean remove(Object obj) {
                        if (obj instanceof Map.Entry) {
                            Map.Entry entry = (Map.Entry) obj;
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            int iLIZJ = C186R.LIZJ(key);
                            int iFindEntryByValue = this.a.findEntryByValue(key, iLIZJ);
                            if (iFindEntryByValue != -1 && Objects.equal(this.a.keys[iFindEntryByValue], value)) {
                                this.a.removeEntryValueHashKnown(iFindEntryByValue, iLIZJ);
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                };
                this.a = abstractC2381561I4p;
                return abstractC2381561I4p;
            }
            return c2381531I4m;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> values() {
            return this.forward.keySet();
        }

        public Inverse(HashBiMap<K, V> hashBiMap) {
            this.forward = hashBiMap;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.forward.inverse = this;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.forward.containsValue(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(Object obj) {
            return this.forward.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K get(Object obj) {
            return this.forward.getInverse(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K remove(Object obj) {
            return this.forward.removeInverse(obj);
        }

        public K forcePut(V v, K k) {
            return this.forward.putInverse(v, k, true);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K put(V v, K k) {
            return this.forward.putInverse(v, k, false);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        C2381551I4o c2381551I4o = this.i;
        if (c2381551I4o == null) {
            AbstractC2381561I4p<K, V, Map.Entry<K, V>> abstractC2381561I4p = new AbstractC2381561I4p<K, V, Map.Entry<K, V>>() { // from class: X.1I4o
                {
                    super(this.b);
                }

                @Override // X.AbstractC2381561I4p
                public final Object LIZ(final int i) {
                    final HashBiMap hashBiMap = this.b;
                    return new AnonymousClass1854<K, V>(i) { // from class: X.1I4r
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
                            return this.c.values[i2];
                        }

                        public final void LIZ() {
                            int i2 = this.b;
                            if (i2 != -1) {
                                HashBiMap hashBiMap2 = this.c;
                                if (i2 <= hashBiMap2.size && Objects.equal(hashBiMap2.keys[i2], this.a)) {
                                    return;
                                }
                            }
                            this.b = this.c.findEntryByKey(this.a);
                        }

                        @Override // X.AnonymousClass1854, java.util.Map.Entry
                        public final V setValue(V v) {
                            LIZ();
                            int i2 = this.b;
                            if (i2 == -1) {
                                return (V) this.c.put(this.a, v);
                            }
                            V v2 = this.c.values[i2];
                            if (Objects.equal(v2, v)) {
                                return v;
                            }
                            this.c.replaceValueInEntry(this.b, v, false);
                            return v2;
                        }

                        {
                            this.a = this.c.keys[i];
                            this.b = i;
                        }
                    };
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final boolean contains(Object obj) {
                    if (!(obj instanceof Map.Entry)) {
                        return false;
                    }
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    int iFindEntryByKey = this.b.findEntryByKey(key);
                    if (iFindEntryByKey == -1 || !Objects.equal(value, this.b.values[iFindEntryByKey])) {
                        return false;
                    }
                    return true;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final boolean remove(Object obj) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        int iLIZJ = C186R.LIZJ(key);
                        int iFindEntryByKey = this.b.findEntryByKey(key, iLIZJ);
                        if (iFindEntryByKey != -1 && Objects.equal(value, this.b.values[iFindEntryByKey])) {
                            this.b.removeEntryKeyHashKnown(iFindEntryByKey, iLIZJ);
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
            };
            this.i = abstractC2381561I4p;
            return abstractC2381561I4p;
        }
        return c2381551I4o;
    }

    public InterfaceC789350Ur4<V, K> inverse() {
        InterfaceC789350Ur4<V, K> interfaceC789350Ur4 = this.inverse;
        if (interfaceC789350Ur4 == null) {
            Inverse inverse = new Inverse(this);
            this.inverse = inverse;
            return inverse;
        }
        return interfaceC789350Ur4;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        C2381591I4s c2381591I4s = this.g;
        if (c2381591I4s == null) {
            AbstractC2381561I4p<K, V, K> abstractC2381561I4p = new AbstractC2381561I4p<K, V, K>() { // from class: X.1I4s
                {
                    super(this.b);
                }

                @Override // X.AbstractC2381561I4p
                public final K LIZ(int i) {
                    return this.b.keys[i];
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final boolean contains(Object obj) {
                    return this.b.containsKey(obj);
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final boolean remove(Object obj) {
                    int iLIZJ = C186R.LIZJ(obj);
                    int iFindEntryByKey = this.b.findEntryByKey(obj, iLIZJ);
                    if (iFindEntryByKey != -1) {
                        this.b.removeEntryKeyHashKnown(iFindEntryByKey, iLIZJ);
                        return true;
                    }
                    return false;
                }
            };
            this.g = abstractC2381561I4p;
            return abstractC2381561I4p;
        }
        return c2381591I4s;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<V> values() {
        C2381601I4t c2381601I4t = this.h;
        if (c2381601I4t == null) {
            AbstractC2381561I4p<K, V, V> abstractC2381561I4p = new AbstractC2381561I4p<K, V, V>() { // from class: X.1I4t
                {
                    super(this.b);
                }

                @Override // X.AbstractC2381561I4p
                public final V LIZ(int i) {
                    return this.b.values[i];
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final boolean contains(Object obj) {
                    return this.b.containsValue(obj);
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public final boolean remove(Object obj) {
                    int iLIZJ = C186R.LIZJ(obj);
                    int iFindEntryByValue = this.b.findEntryByValue(obj, iLIZJ);
                    if (iFindEntryByValue != -1) {
                        this.b.removeEntryValueHashKnown(iFindEntryByValue, iLIZJ);
                        return true;
                    }
                    return false;
                }
            };
            this.h = abstractC2381561I4p;
            return abstractC2381561I4p;
        }
        return c2381601I4t;
    }

    public static <K, V> HashBiMap<K, V> create() {
        return create(16);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.keys, 0, this.size, (Object) null);
        Arrays.fill(this.values, 0, this.size, (Object) null);
        Arrays.fill(this.a, -1);
        Arrays.fill(this.b, -1);
        Arrays.fill(this.c, 0, this.size, -1);
        Arrays.fill(this.d, 0, this.size, -1);
        Arrays.fill(this.f, 0, this.size, -1);
        Arrays.fill(this.nextInInsertionOrder, 0, this.size, -1);
        this.size = 0;
        this.firstInInsertionOrder = -2;
        this.e = -2;
        this.modCount++;
    }

    public HashBiMap(int i) {
        init(i);
    }

    public static int[] LIZIZ(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    public static <K, V> HashBiMap<K, V> create(int i) {
        return new HashBiMap<>(i);
    }

    public final int LIZ(int i) {
        return i & (this.a.length - 1);
    }

    public static <K, V> HashBiMap<K, V> create(Map<? extends K, ? extends V> map) {
        HashBiMap<K, V> hashBiMapCreate = create(map.size());
        hashBiMapCreate.putAll(map);
        return hashBiMapCreate;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (findEntryByKey(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (findEntryByValue(obj) != -1) {
            return true;
        }
        return false;
    }

    public int findEntryByKey(Object obj) {
        return findEntryByKey(obj, C186R.LIZJ(obj));
    }

    public int findEntryByValue(Object obj) {
        return findEntryByValue(obj, C186R.LIZJ(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        int iFindEntryByKey = findEntryByKey(obj);
        if (iFindEntryByKey == -1) {
            return null;
        }
        return this.values[iFindEntryByKey];
    }

    public K getInverse(Object obj) {
        int iFindEntryByValue = findEntryByValue(obj);
        if (iFindEntryByValue == -1) {
            return null;
        }
        return this.keys[iFindEntryByValue];
    }

    public void removeEntry(int i) {
        removeEntryKeyHashKnown(i, C186R.LIZJ(this.keys[i]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        init(16);
        for (int i2 = 0; i2 < i; i2++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        int iLIZJ = C186R.LIZJ(obj);
        int iFindEntryByKey = findEntryByKey(obj, iLIZJ);
        if (iFindEntryByKey == -1) {
            return null;
        }
        V v = this.values[iFindEntryByKey];
        removeEntryKeyHashKnown(iFindEntryByKey, iLIZJ);
        return v;
    }

    public K removeInverse(Object obj) {
        int iLIZJ = C186R.LIZJ(obj);
        int iFindEntryByValue = findEntryByValue(obj, iLIZJ);
        if (iFindEntryByValue == -1) {
            return null;
        }
        K k = this.keys[iFindEntryByValue];
        removeEntryValueHashKnown(iFindEntryByValue, iLIZJ);
        return k;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        for (Map.Entry<K, V> entry : entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    public void init(int i) {
        C185E.LIZIZ(i, "expectedSize");
        int iLIZ = C186R.LIZ(1.0d, i);
        this.size = 0;
        this.keys = (K[]) new Object[i];
        this.values = (V[]) new Object[i];
        this.a = LIZIZ(iLIZ);
        this.b = LIZIZ(iLIZ);
        this.c = LIZIZ(i);
        this.d = LIZIZ(i);
        this.firstInInsertionOrder = -2;
        this.e = -2;
        this.f = LIZIZ(i);
        this.nextInInsertionOrder = LIZIZ(i);
    }

    public final void LJ(int i) {
        int[] iArr = this.c;
        if (iArr.length < i) {
            int iLIZ = C185G.LIZ(iArr.length, i);
            this.keys = (K[]) Arrays.copyOf(this.keys, iLIZ);
            this.values = (V[]) Arrays.copyOf(this.values, iLIZ);
            int[] iArr2 = this.c;
            int length = iArr2.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr2, iLIZ);
            Arrays.fill(iArrCopyOf, length, iLIZ, -1);
            this.c = iArrCopyOf;
            int[] iArr3 = this.d;
            int length2 = iArr3.length;
            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, iLIZ);
            Arrays.fill(iArrCopyOf2, length2, iLIZ, -1);
            this.d = iArrCopyOf2;
            int[] iArr4 = this.f;
            int length3 = iArr4.length;
            int[] iArrCopyOf3 = Arrays.copyOf(iArr4, iLIZ);
            Arrays.fill(iArrCopyOf3, length3, iLIZ, -1);
            this.f = iArrCopyOf3;
            int[] iArr5 = this.nextInInsertionOrder;
            int length4 = iArr5.length;
            int[] iArrCopyOf4 = Arrays.copyOf(iArr5, iLIZ);
            Arrays.fill(iArrCopyOf4, length4, iLIZ, -1);
            this.nextInInsertionOrder = iArrCopyOf4;
        }
        if (this.a.length < i) {
            int iLIZ2 = C186R.LIZ(1.0d, i);
            this.a = LIZIZ(iLIZ2);
            this.b = LIZIZ(iLIZ2);
            for (int i2 = 0; i2 < this.size; i2++) {
                int iLIZ3 = LIZ(C186R.LIZJ(this.keys[i2]));
                int[] iArr6 = this.c;
                int[] iArr7 = this.a;
                iArr6[i2] = iArr7[iLIZ3];
                iArr7[iLIZ3] = i2;
                int iLIZ4 = LIZ(C186R.LIZJ(this.values[i2]));
                int[] iArr8 = this.d;
                int[] iArr9 = this.b;
                iArr8[i2] = iArr9[iLIZ4];
                iArr9[iLIZ4] = i2;
            }
        }
    }

    public V forcePut(K k, V v) {
        return put(k, v, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        return put(k, v, false);
    }

    public void removeEntryKeyHashKnown(int i, int i2) {
        LJIIIIZZ(i, i2, C186R.LIZJ(this.values[i]));
    }

    public void removeEntryValueHashKnown(int i, int i2) {
        LJIIIIZZ(i, C186R.LIZJ(this.keys[i]), i2);
    }

    public final void LJFF(int i, int i2) {
        boolean z;
        if (i != -1) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        int iLIZ = LIZ(i2);
        int[] iArr = this.c;
        int[] iArr2 = this.a;
        iArr[i] = iArr2[iLIZ];
        iArr2[iLIZ] = i;
    }

    public final void LJI(int i, int i2) {
        boolean z;
        if (i != -1) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        int iLIZ = LIZ(i2);
        int[] iArr = this.d;
        int[] iArr2 = this.b;
        iArr[i] = iArr2[iLIZ];
        iArr2[iLIZ] = i;
    }

    public final void LJIIIZ(int i, int i2) {
        if (i == -2) {
            this.firstInInsertionOrder = i2;
        } else {
            this.nextInInsertionOrder[i] = i2;
        }
        if (i2 == -2) {
            this.e = i;
        } else {
            this.f[i2] = i;
        }
    }

    public int findEntryByKey(Object obj, int i) {
        return findEntry(obj, i, this.a, this.c, this.keys);
    }

    public int findEntryByValue(Object obj, int i) {
        return findEntry(obj, i, this.b, this.d, this.values);
    }

    public final void LIZJ(int i, int i2) {
        boolean z;
        if (i != -1) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        int iLIZ = LIZ(i2);
        int[] iArr = this.a;
        int i3 = iArr[iLIZ];
        if (i3 == i) {
            int[] iArr2 = this.c;
            iArr[iLIZ] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = this.c[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            if (i3 != -1) {
                if (i3 == i) {
                    int[] iArr3 = this.c;
                    iArr3[i5] = iArr3[i];
                    iArr3[i] = -1;
                    return;
                }
                i4 = this.c[i3];
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Expected to find entry with key ");
                sb.append(this.keys[i]);
                throw new AssertionError(StringBuilderCache.release(sb));
            }
        }
    }

    public final void LIZLLL(int i, int i2) {
        boolean z;
        if (i != -1) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        int iLIZ = LIZ(i2);
        int[] iArr = this.b;
        int i3 = iArr[iLIZ];
        if (i3 == i) {
            int[] iArr2 = this.d;
            iArr[iLIZ] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = this.d[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            if (i3 != -1) {
                if (i3 == i) {
                    int[] iArr3 = this.d;
                    iArr3[i5] = iArr3[i];
                    iArr3[i] = -1;
                    return;
                }
                i4 = this.d[i3];
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Expected to find entry with value ");
                sb.append(this.values[i]);
                throw new AssertionError(StringBuilderCache.release(sb));
            }
        }
    }

    public V put(K k, V v, boolean z) {
        boolean z2;
        int iLIZJ = C186R.LIZJ(k);
        int iFindEntryByKey = findEntryByKey(k, iLIZJ);
        if (iFindEntryByKey != -1) {
            V v2 = this.values[iFindEntryByKey];
            if (Objects.equal(v2, v)) {
                return v;
            }
            replaceValueInEntry(iFindEntryByKey, v, z);
            return v2;
        }
        int iLIZJ2 = C186R.LIZJ(v);
        int iFindEntryByValue = findEntryByValue(v, iLIZJ2);
        if (z) {
            if (iFindEntryByValue != -1) {
                removeEntryValueHashKnown(iFindEntryByValue, iLIZJ2);
            }
        } else {
            if (iFindEntryByValue == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Preconditions.checkArgument(z2, "Value already present: %s", v);
        }
        LJ(this.size + 1);
        K[] kArr = this.keys;
        int i = this.size;
        kArr[i] = k;
        this.values[i] = v;
        LJFF(i, iLIZJ);
        LJI(this.size, iLIZJ2);
        LJIIIZ(this.e, this.size);
        LJIIIZ(this.size, -2);
        this.size++;
        this.modCount++;
        return null;
    }

    public K putInverse(V v, K k, boolean z) {
        boolean z2;
        int i;
        int iLIZJ = C186R.LIZJ(v);
        int iFindEntryByValue = findEntryByValue(v, iLIZJ);
        if (iFindEntryByValue != -1) {
            K k2 = this.keys[iFindEntryByValue];
            if (Objects.equal(k2, k)) {
                return k;
            }
            replaceKeyInEntry(iFindEntryByValue, k, z);
            return k2;
        }
        int i2 = this.e;
        int iLIZJ2 = C186R.LIZJ(k);
        int iFindEntryByKey = findEntryByKey(k, iLIZJ2);
        if (z) {
            if (iFindEntryByKey != -1) {
                i2 = this.f[iFindEntryByKey];
                removeEntryKeyHashKnown(iFindEntryByKey, iLIZJ2);
            }
        } else {
            if (iFindEntryByKey == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Preconditions.checkArgument(z2, "Key already present: %s", k);
        }
        LJ(this.size + 1);
        K[] kArr = this.keys;
        int i3 = this.size;
        kArr[i3] = k;
        this.values[i3] = v;
        LJFF(i3, iLIZJ2);
        LJI(this.size, iLIZJ);
        if (i2 == -2) {
            i = this.firstInInsertionOrder;
        } else {
            i = this.nextInInsertionOrder[i2];
        }
        LJIIIZ(i2, this.size);
        LJIIIZ(this.size, i);
        this.size++;
        this.modCount++;
        return null;
    }

    public void replaceKeyInEntry(int i, K k, boolean z) {
        boolean z2;
        int i2;
        if (i != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        Preconditions.checkArgument(z2);
        int iLIZJ = C186R.LIZJ(k);
        int iFindEntryByKey = findEntryByKey(k, iLIZJ);
        int i3 = this.e;
        if (iFindEntryByKey != -1) {
            if (z) {
                i3 = this.f[iFindEntryByKey];
                i2 = this.nextInInsertionOrder[iFindEntryByKey];
                removeEntryKeyHashKnown(iFindEntryByKey, iLIZJ);
                if (i == this.size) {
                    i = iFindEntryByKey;
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Key already present in map: ");
                sb.append(k);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        } else {
            i2 = -2;
        }
        if (i3 == i) {
            i3 = this.f[i];
        } else if (i3 == this.size) {
            i3 = iFindEntryByKey;
        }
        if (i2 == i) {
            iFindEntryByKey = this.nextInInsertionOrder[i];
        } else if (i2 != this.size) {
            iFindEntryByKey = i2;
        }
        LJIIIZ(this.f[i], this.nextInInsertionOrder[i]);
        LIZJ(i, C186R.LIZJ(this.keys[i]));
        this.keys[i] = k;
        LJFF(i, C186R.LIZJ(k));
        LJIIIZ(i3, i);
        LJIIIZ(i, iFindEntryByKey);
    }

    public void replaceValueInEntry(int i, V v, boolean z) {
        boolean z2;
        if (i != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        Preconditions.checkArgument(z2);
        int iLIZJ = C186R.LIZJ(v);
        int iFindEntryByValue = findEntryByValue(v, iLIZJ);
        if (iFindEntryByValue != -1) {
            if (z) {
                removeEntryValueHashKnown(iFindEntryByValue, iLIZJ);
                if (i == this.size) {
                    i = iFindEntryByValue;
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Value already present in map: ");
                sb.append(v);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        LIZLLL(i, C186R.LIZJ(this.values[i]));
        this.values[i] = v;
        LJI(i, iLIZJ);
    }

    public final void LJIIIIZZ(int i, int i2, int i3) {
        boolean z;
        if (i != -1) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        LIZJ(i, i2);
        LIZLLL(i, i3);
        LJIIIZ(this.f[i], this.nextInInsertionOrder[i]);
        int i4 = this.size - 1;
        if (i4 != i) {
            int i5 = this.f[i4];
            int i6 = this.nextInInsertionOrder[i4];
            LJIIIZ(i5, i);
            LJIIIZ(i, i6);
            K[] kArr = this.keys;
            K k = kArr[i4];
            V[] vArr = this.values;
            V v = vArr[i4];
            kArr[i] = k;
            vArr[i] = v;
            int iLIZ = LIZ(C186R.LIZJ(k));
            int[] iArr = this.a;
            int i7 = iArr[iLIZ];
            if (i7 == i4) {
                iArr[iLIZ] = i;
            } else {
                int i8 = this.c[i7];
                while (i8 != i4) {
                    i7 = i8;
                    i8 = this.c[i8];
                }
                this.c[i7] = i;
            }
            int[] iArr2 = this.c;
            iArr2[i] = iArr2[i4];
            iArr2[i4] = -1;
            int iLIZ2 = LIZ(C186R.LIZJ(v));
            int[] iArr3 = this.b;
            int i9 = iArr3[iLIZ2];
            if (i9 == i4) {
                iArr3[iLIZ2] = i;
            } else {
                int i10 = this.d[i9];
                while (i10 != i4) {
                    i9 = i10;
                    i10 = this.d[i10];
                }
                this.d[i9] = i;
            }
            int[] iArr4 = this.d;
            iArr4[i] = iArr4[i4];
            iArr4[i4] = -1;
        }
        K[] kArr2 = this.keys;
        int i11 = this.size;
        kArr2[i11 - 1] = null;
        this.values[i11 - 1] = null;
        this.size = i11 - 1;
        this.modCount++;
    }

    public int findEntry(Object obj, int i, int[] iArr, int[] iArr2, Object[] objArr) {
        int i2 = iArr[LIZ(i)];
        while (i2 != -1) {
            if (Objects.equal(objArr[i2], obj)) {
                return i2;
            }
            i2 = iArr2[i2];
        }
        return -1;
    }
}
