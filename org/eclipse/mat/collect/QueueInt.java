package org.eclipse.mat.collect;

import org.eclipse.mat.parser.internal.Messages;

/* loaded from: classes49.dex */
public class QueueInt {
    public int capacity;
    public int[] data;
    public int headIdx;
    public int size;
    public int tailIdx;

    public final int size() {
        return this.size;
    }

    public final int get() {
        int i = this.size;
        if (i != 0) {
            int[] iArr = this.data;
            int i2 = this.headIdx;
            int i3 = iArr[i2];
            int i4 = i2 + 1;
            this.headIdx = i4;
            this.size = i - 1;
            if (i4 == this.capacity) {
                this.headIdx = 0;
            }
            return i3;
        }
        throw new ArrayIndexOutOfBoundsException(Messages.QueueInt_ZeroSizeQueue);
    }

    public QueueInt(int i) {
        this.capacity = i;
        this.data = new int[i];
    }

    public final void put(int i) {
        int i2 = this.tailIdx;
        int i3 = this.capacity;
        if (i2 == i3) {
            this.tailIdx = 0;
        }
        if (this.size == i3) {
            int i4 = i3 << 1;
            this.capacity = i4;
            int[] iArr = new int[i4];
            int[] iArr2 = this.data;
            int length = iArr2.length;
            int i5 = this.headIdx;
            int i6 = length - i5;
            System.arraycopy(iArr2, i5, iArr, 0, i6);
            int i7 = this.tailIdx;
            if (i7 > 0) {
                System.arraycopy(this.data, 0, iArr, i6, i7);
            }
            this.headIdx = 0;
            this.tailIdx = this.data.length;
            this.data = iArr;
        }
        int[] iArr3 = this.data;
        int i8 = this.tailIdx;
        iArr3[i8] = i;
        this.size++;
        this.tailIdx = i8 + 1;
    }
}
