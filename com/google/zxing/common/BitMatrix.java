package com.google.zxing.common;

import X.C1779130wI0;
import java.util.Arrays;

/* loaded from: classes30.dex */
public final class BitMatrix implements Cloneable {
    public final int a;
    public final int b;
    public final int c;
    public final int[] d;

    public BitMatrix() {
        throw null;
    }

    public int getHeight() {
        return this.b;
    }

    public int getWidth() {
        return this.a;
    }

    public final Object clone() {
        return new BitMatrix(this.a, this.b, this.c, (int[]) this.d.clone());
    }

    public final int hashCode() {
        int i = this.a;
        return (((((((i * 31) + i) * 31) + this.b) * 31) + this.c) * 31) + Arrays.hashCode(this.d);
    }

    public final int[] LIZIZ() {
        for (int length = this.d.length - 1; length >= 0; length--) {
            if (this.d[length] != 0) {
                int i = this.c;
                int i2 = length / i;
                int i3 = (length % i) << 5;
                int i4 = this.d[length];
                int i5 = 31;
                while ((i4 >>> i5) == 0) {
                    i5--;
                }
                return new int[]{i3 + i5, i2};
            }
        }
        return null;
    }

    public final int[] LJFF() {
        int[] iArr;
        int i = 0;
        while (true) {
            iArr = this.d;
            if (i >= iArr.length || iArr[i] != 0) {
                break;
            }
            i++;
        }
        if (i == iArr.length) {
            return null;
        }
        int i2 = this.c;
        int i3 = i / i2;
        int i4 = (i % i2) << 5;
        int i5 = iArr[i];
        int i6 = 0;
        while ((i5 << (31 - i6)) == 0) {
            i6++;
        }
        return new int[]{i4 + i6, i3};
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(this.b * (this.a + 1));
        for (int i = 0; i < this.b; i++) {
            for (int i2 = 0; i2 < this.a; i2++) {
                if (get(i2, i)) {
                    str = "X ";
                } else {
                    str = "  ";
                }
                sb.append(str);
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof BitMatrix)) {
            return false;
        }
        BitMatrix bitMatrix = (BitMatrix) obj;
        if (this.a != bitMatrix.a || this.b != bitMatrix.b || this.c != bitMatrix.c || !Arrays.equals(this.d, bitMatrix.d)) {
            return false;
        }
        return true;
    }

    public BitMatrix(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.a = i;
            this.b = i2;
            int i3 = (i + 31) / 32;
            this.c = i3;
            this.d = new int[i3 * i2];
            return;
        }
        throw new IllegalArgumentException("Both dimensions must be greater than 0");
    }

    public final void LIZ(int i, int i2) {
        int i3 = (i2 * this.c) + (i / 32);
        int[] iArr = this.d;
        iArr[i3] = (1 << (i & 31)) ^ iArr[i3];
    }

    public final void LJII(int i, int i2) {
        int i3 = (i2 * this.c) + (i / 32);
        int[] iArr = this.d;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    public boolean get(int i, int i2) {
        if (((this.d[(i2 * this.c) + (i / 32)] >>> (i & 31)) & 1) != 0) {
            return true;
        }
        return false;
    }

    public final C1779130wI0 LIZJ(int i, C1779130wI0 c1779130wI0) {
        int i2 = c1779130wI0.b;
        int i3 = this.a;
        if (i2 < i3) {
            c1779130wI0 = new C1779130wI0(i3);
        } else {
            int length = c1779130wI0.a.length;
            for (int i4 = 0; i4 < length; i4++) {
                c1779130wI0.a[i4] = 0;
            }
        }
        int i5 = i * this.c;
        for (int i6 = 0; i6 < this.c; i6++) {
            c1779130wI0.a[(i6 << 5) / 32] = this.d[i5 + i6];
        }
        return c1779130wI0;
    }

    public BitMatrix(int i, int i2, int i3, int[] iArr) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = iArr;
    }

    public final void LJIIIIZZ(int i, int i2, int i3, int i4) {
        if (i2 >= 0 && i >= 0) {
            if (i4 > 0 && i3 > 0) {
                int i5 = i3 + i;
                int i6 = i4 + i2;
                if (i6 <= this.b && i5 <= this.a) {
                    while (i2 < i6) {
                        int i7 = this.c * i2;
                        for (int i8 = i; i8 < i5; i8++) {
                            int[] iArr = this.d;
                            int i9 = (i8 / 32) + i7;
                            iArr[i9] = iArr[i9] | (1 << (i8 & 31));
                        }
                        i2++;
                    }
                    return;
                }
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        throw new IllegalArgumentException("Left and top must be nonnegative");
    }
}
