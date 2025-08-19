package com.google.common.collect;

import java.util.Arrays;

/* loaded from: classes49.dex */
public class CompactLinkedHashMap<K, V> extends CompactHashMap<K, V> {
    public final boolean accessOrder;
    public transient int f;
    public transient int g;
    public transient long[] links;

    @Override // com.google.common.collect.CompactHashMap
    public int firstEntryIndex() {
        return this.f;
    }

    public static <K, V> CompactLinkedHashMap<K, V> create() {
        return new CompactLinkedHashMap<>();
    }

    @Override // com.google.common.collect.CompactHashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        super.clear();
        this.f = -2;
        this.g = -2;
    }

    public CompactLinkedHashMap() {
        this(3);
    }

    public static <K, V> CompactLinkedHashMap<K, V> createWithExpectedSize(int i) {
        return new CompactLinkedHashMap<>(i);
    }

    @Override // com.google.common.collect.CompactHashMap
    public int getSuccessor(int i) {
        return (int) this.links[i];
    }

    public CompactLinkedHashMap(int i) {
        this(i, 1.0f, false);
    }

    @Override // com.google.common.collect.CompactHashMap
    public void resizeEntries(int i) {
        super.resizeEntries(i);
        this.links = Arrays.copyOf(this.links, i);
    }

    @Override // com.google.common.collect.CompactHashMap
    public void accessEntry(int i) {
        if (this.accessOrder) {
            LIZJ((int) (this.links[i] >>> 32), getSuccessor(i));
            LIZJ(this.g, i);
            LIZJ(i, -2);
            this.modCount++;
        }
    }

    @Override // com.google.common.collect.CompactHashMap
    public void moveLastEntry(int i) {
        int size = size() - 1;
        LIZJ((int) (this.links[i] >>> 32), getSuccessor(i));
        if (i < size) {
            LIZJ((int) (this.links[size] >>> 32), i);
            LIZJ(i, getSuccessor(size));
        }
        super.moveLastEntry(i);
    }

    @Override // com.google.common.collect.CompactHashMap
    public int adjustAfterRemove(int i, int i2) {
        if (i >= size()) {
            return i2;
        }
        return i;
    }

    @Override // com.google.common.collect.CompactHashMap
    public void init(int i, float f) {
        super.init(i, f);
        this.f = -2;
        this.g = -2;
        long[] jArr = new long[i];
        this.links = jArr;
        Arrays.fill(jArr, -1L);
    }

    public final void LIZJ(int i, int i2) {
        if (i == -2) {
            this.f = i2;
        } else {
            long[] jArr = this.links;
            jArr[i] = (jArr[i] & (-4294967296L)) | (i2 & 4294967295L);
        }
        if (i2 == -2) {
            this.g = i;
        } else {
            long[] jArr2 = this.links;
            jArr2[i2] = (4294967295L & jArr2[i2]) | (i << 32);
        }
    }

    public CompactLinkedHashMap(int i, float f, boolean z) {
        super(i, f);
        this.accessOrder = z;
    }

    @Override // com.google.common.collect.CompactHashMap
    public void insertEntry(int i, K k, V v, int i2) {
        super.insertEntry(i, k, v, i2);
        LIZJ(this.g, i);
        LIZJ(i, -2);
    }
}
