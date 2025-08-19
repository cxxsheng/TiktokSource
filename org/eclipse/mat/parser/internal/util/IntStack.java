package org.eclipse.mat.parser.internal.util;

/* loaded from: classes49.dex */
public class IntStack {
    public int[] data;
    public int size;

    public final int capacity() {
        return this.data.length;
    }

    public final int size() {
        return this.size;
    }

    public IntStack() {
        this(16);
    }

    public final int peek() {
        return this.data[this.size - 1];
    }

    public final int pop() {
        int[] iArr = this.data;
        int i = this.size - 1;
        this.size = i;
        return iArr[i];
    }

    public IntStack(int i) {
        this.data = new int[i];
    }

    public final void push(int i) {
        int i2 = this.size;
        int[] iArr = this.data;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[iArr.length << 1];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.data = iArr2;
        }
        int[] iArr3 = this.data;
        int i3 = this.size;
        this.size = i3 + 1;
        iArr3[i3] = i;
    }
}
