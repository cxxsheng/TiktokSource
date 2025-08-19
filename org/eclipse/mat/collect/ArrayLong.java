package org.eclipse.mat.collect;

import java.util.Arrays;

/* loaded from: classes49.dex */
public final class ArrayLong {
    public long[] elements;
    public int size;

    public void clear() {
        this.size = 0;
    }

    public int size() {
        return this.size;
    }

    public boolean isEmpty() {
        if (this.size == 0) {
            return true;
        }
        return false;
    }

    public IteratorLong iterator() {
        return new IteratorLong() { // from class: org.eclipse.mat.collect.ArrayLong.1
            public int index;

            @Override // org.eclipse.mat.collect.IteratorLong
            public boolean hasNext() {
                if (this.index < ArrayLong.this.size) {
                    return true;
                }
                return false;
            }

            @Override // org.eclipse.mat.collect.IteratorLong
            public long next() {
                long[] jArr = ArrayLong.this.elements;
                int i = this.index;
                this.index = i + 1;
                return jArr[i];
            }
        };
    }

    public long firstElement() {
        if (this.size != 0) {
            return this.elements[0];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public long lastElement() {
        return this.elements[this.size - 1];
    }

    public void sort() {
        Arrays.sort(this.elements, 0, this.size);
    }

    public long[] toArray() {
        int i = this.size;
        long[] jArr = new long[i];
        System.arraycopy(this.elements, 0, jArr, 0, i);
        return jArr;
    }

    public ArrayLong() {
        this(10);
    }

    public ArrayLong(int i) {
        this.elements = new long[i];
    }

    public ArrayLong(long[] jArr) {
        this(jArr.length);
        System.arraycopy(jArr, 0, this.elements, 0, jArr.length);
        this.size = jArr.length;
    }

    public ArrayLong(ArrayLong arrayLong) {
        this(arrayLong.size);
        System.arraycopy(arrayLong.elements, 0, this.elements, 0, arrayLong.size);
        this.size = arrayLong.size;
    }

    private void ensureCapacity(int i) {
        long[] jArr = this.elements;
        int length = jArr.length;
        if (i > length) {
            int i2 = ((length * 3) / 2) + 1;
            if (i2 >= i) {
                i = i2;
            }
            long[] jArr2 = new long[i];
            this.elements = jArr2;
            System.arraycopy(jArr, 0, jArr2, 0, this.size);
        }
    }

    public void add(long j) {
        ensureCapacity(this.size + 1);
        long[] jArr = this.elements;
        int i = this.size;
        this.size = i + 1;
        jArr[i] = j;
    }

    public void addAll(ArrayLong arrayLong) {
        ensureCapacity(this.size + arrayLong.size);
        System.arraycopy(arrayLong.elements, 0, this.elements, this.size, arrayLong.size);
        this.size += arrayLong.size;
    }

    public long get(int i) {
        if (i >= 0 && i < this.size) {
            return this.elements[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    public void addAll(long[] jArr) {
        ensureCapacity(this.size + jArr.length);
        System.arraycopy(jArr, 0, this.elements, this.size, jArr.length);
        this.size += jArr.length;
    }

    public long set(int i, long j) {
        if (i >= 0 && i < this.size) {
            long[] jArr = this.elements;
            long j2 = jArr[i];
            jArr[i] = j;
            return j2;
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }
}
