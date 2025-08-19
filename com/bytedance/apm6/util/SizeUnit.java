package com.bytedance.apm6.util;

/* loaded from: classes21.dex */
public enum SizeUnit {
    B(0),
    KB(1),
    MB(2),
    GB(3),
    TB(4),
    PB(5);

    public long bytes = -1;
    public int exponent;

    public long getBytes() {
        long j = this.bytes;
        if (j > 0) {
            return j;
        }
        long j2 = 1;
        for (int i = 0; i < this.exponent; i++) {
            j2 *= 1024;
        }
        this.bytes = j2;
        return j2;
    }

    public double getByUnit(SizeUnit sizeUnit) {
        return (getBytes() * 1.0d) / sizeUnit.getBytes();
    }

    public long getLongByUnit(SizeUnit sizeUnit) {
        return getBytes() / sizeUnit.getBytes();
    }

    SizeUnit(int i) {
        this.exponent = i;
    }
}
