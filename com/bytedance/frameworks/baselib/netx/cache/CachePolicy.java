package com.bytedance.frameworks.baselib.netx.cache;

/* loaded from: classes21.dex */
public final class CachePolicy {
    public int LIZ;
    public int LIZIZ;
    public final int LIZJ;
    public String LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public CachePolicy() {
        int i = 0;
        this(i, i, i, null, 15);
    }

    public CachePolicy(int i, int i2, int i3, String str) {
        this.LIZJ = i2;
        this.LIZLLL = str;
        this.LIZ = i3;
        this.LIZIZ = i;
    }

    public /* synthetic */ CachePolicy(int i, int i2, int i3, String str, int i4) {
        this((i4 & 1) != 0 ? 1000 : i, (i4 & 2) != 0 ? 1 : i2, (i4 & 4) != 0 ? 1 : i3, (i4 & 8) != 0 ? null : str);
    }
}
