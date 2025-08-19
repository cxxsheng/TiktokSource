package com.facebook.yoga;

/* loaded from: classes32.dex */
public class YogaMeasureOutput {
    public static long make(int i, int i2) {
        return Float.floatToRawIntBits(i2) | (Float.floatToRawIntBits(i) << 32);
    }
}
