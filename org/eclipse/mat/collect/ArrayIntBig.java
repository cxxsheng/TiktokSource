package org.eclipse.mat.collect;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes21.dex */
public final class ArrayIntBig implements Serializable {
    public static final long serialVersionUID = 1;
    public int[] page;
    public ArrayList<int[]> pages = new ArrayList<>();
    public int length = 0;

    public final int length() {
        return this.length;
    }

    public boolean isEmpty() {
        if (this.length == 0) {
            return true;
        }
        return false;
    }

    public final long consumption() {
        return this.pages.size() << 12;
    }

    public final int[] toArray() {
        int[] iArr = new int[this.length];
        int i = 0;
        while (true) {
            int i2 = this.length;
            if (i < i2) {
                int iMin = Math.min(i2 - i, 1024);
                System.arraycopy(this.pages.get(i >> 10), 0, iArr, i, iMin);
                i += iMin;
            } else {
                return iArr;
            }
        }
    }

    public final void add(int i) {
        int i2 = this.length;
        this.length = i2 + 1;
        int i3 = i2 & 1023;
        if (i3 == 0) {
            ArrayList<int[]> arrayList = this.pages;
            int[] iArr = new int[1024];
            this.page = iArr;
            arrayList.add(iArr);
        }
        this.page[i3] = i;
    }

    public final int get(int i) {
        if (i < this.length) {
            return this.pages.get(i >> 10)[i & 1023];
        }
        throw new IndexOutOfBoundsException();
    }

    public final void addAll(int[] iArr) {
        int iMin;
        int i = this.length & 1023;
        if (i == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(iArr.length, 1024 - i);
            if (iMin > 0) {
                System.arraycopy(iArr, 0, this.pages.get(this.length >> 10), this.length & 1023, iMin);
                this.length += iMin;
            }
        }
        while (iMin < iArr.length) {
            ArrayList<int[]> arrayList = this.pages;
            int[] iArr2 = new int[1024];
            this.page = iArr2;
            arrayList.add(iArr2);
            int iMin2 = Math.min(iArr.length - iMin, 1024);
            System.arraycopy(iArr, iMin, this.page, 0, iMin2);
            iMin += iMin2;
            this.length += iMin2;
        }
    }
}
