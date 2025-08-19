package org.eclipse.mat.collect;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.Serializable;
import java.util.NoSuchElementException;

/* loaded from: classes49.dex */
public final class SetInt implements Serializable {
    public static final long serialVersionUID = 1;
    public int capacity;
    public int[] keys;
    public int limit;
    public int size;
    public int step;
    public boolean[] used;

    public int size() {
        return this.size;
    }

    public IteratorInt iterator() {
        return new IteratorInt() { // from class: org.eclipse.mat.collect.SetInt.1
            public int i = -1;
            public int n;

            @Override // org.eclipse.mat.collect.IteratorInt
            public boolean hasNext() {
                if (this.n < SetInt.this.size) {
                    return true;
                }
                return false;
            }

            @Override // org.eclipse.mat.collect.IteratorInt
            public int next() {
                int i;
                SetInt setInt;
                boolean[] zArr;
                do {
                    i = this.i + 1;
                    this.i = i;
                    setInt = SetInt.this;
                    zArr = setInt.used;
                    if (i >= zArr.length) {
                        throw new NoSuchElementException();
                    }
                } while (!zArr[i]);
                this.n++;
                return setInt.keys[i];
            }
        };
    }

    public SetInt() {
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

    public int[] toArray() {
        int[] iArr = new int[this.size];
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean[] zArr = this.used;
            if (i < zArr.length) {
                if (zArr[i]) {
                    iArr[i2] = this.keys[i];
                    i2++;
                }
                i++;
            } else {
                return iArr;
            }
        }
    }

    public SetInt(int i) {
        init(i);
    }

    public boolean contains(int i) {
        int i2 = Integer.MAX_VALUE & i;
        int i3 = this.capacity;
        while (true) {
            int i4 = i2 % i3;
            if (this.used[i4]) {
                if (this.keys[i4] == i) {
                    return true;
                }
                i2 = i4 + this.step;
                i3 = this.capacity;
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
        this.keys = new int[this.capacity];
    }

    private void resize(int i) {
        int i2;
        boolean[] zArr;
        int i3 = this.size;
        boolean[] zArr2 = this.used;
        int[] iArr = this.keys;
        init(i);
        for (int i4 = 0; i4 < zArr2.length; i4++) {
            if (zArr2[i4]) {
                int i5 = iArr[i4];
                int i6 = Integer.MAX_VALUE & i5;
                int i7 = this.capacity;
                while (true) {
                    i2 = i6 % i7;
                    zArr = this.used;
                    if (!zArr[i2]) {
                        break;
                    }
                    i6 = i2 + this.step;
                    i7 = this.capacity;
                }
                zArr[i2] = true;
                this.keys[i2] = i5;
            }
        }
        this.size = i3;
    }

    public boolean add(int i) {
        if (this.size == this.limit) {
            resize(this.capacity << 1);
        }
        int i2 = Integer.MAX_VALUE & i;
        int i3 = this.capacity;
        while (true) {
            int i4 = i2 % i3;
            boolean[] zArr = this.used;
            if (zArr[i4]) {
                if (this.keys[i4] == i) {
                    return false;
                }
                i2 = i4 + this.step;
                i3 = this.capacity;
            } else {
                zArr[i4] = true;
                this.keys[i4] = i;
                this.size++;
                return true;
            }
        }
    }

    public boolean remove(int i) {
        int i2;
        boolean[] zArr;
        int i3 = i & UserPublishActiveness.INVALID_VALUE;
        int i4 = this.capacity;
        while (true) {
            int i5 = i3 % i4;
            boolean[] zArr2 = this.used;
            if (!zArr2[i5]) {
                return false;
            }
            if (this.keys[i5] == i) {
                zArr2[i5] = false;
                this.size--;
                int i6 = i5 + this.step;
                int i7 = this.capacity;
                while (true) {
                    int i8 = i6 % i7;
                    boolean[] zArr3 = this.used;
                    if (!zArr3[i8]) {
                        return true;
                    }
                    int i9 = this.keys[i8];
                    zArr3[i8] = false;
                    int i10 = i9 & UserPublishActiveness.INVALID_VALUE;
                    int i11 = this.capacity;
                    while (true) {
                        i2 = i10 % i11;
                        zArr = this.used;
                        if (zArr[i2]) {
                            i10 = i2 + this.step;
                            i11 = this.capacity;
                        }
                    }
                    zArr[i2] = true;
                    this.keys[i2] = i9;
                    i6 = i8 + this.step;
                    i7 = this.capacity;
                }
            } else {
                i3 = i5 + this.step;
                i4 = this.capacity;
            }
        }
    }
}
