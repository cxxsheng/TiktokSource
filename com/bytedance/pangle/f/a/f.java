package com.bytedance.pangle.f.a;

/* loaded from: classes3.dex */
public final class f {
    public int[] a;
    public int[] b;

    public final String a(int i) {
        int[] iArr;
        if (i >= 0 && (iArr = this.a) != null && i < iArr.length) {
            int i2 = iArr[i];
            int iA = a(this.b, i2);
            StringBuilder sb = new StringBuilder(iA);
            while (iA != 0) {
                i2 += 2;
                sb.append((char) a(this.b, i2));
                iA--;
            }
            return sb.toString();
        }
        return null;
    }

    public static final int a(int[] iArr, int i) {
        int i2 = iArr[i / 4];
        if ((i % 4) / 2 == 0) {
            return i2 & 65535;
        }
        return i2 >>> 16;
    }
}
