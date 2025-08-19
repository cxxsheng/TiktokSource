package com.bytedance.helios.sdk.detector;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public class ApiConfig {
    public static final String[] LJ = {"start", "end", "sensitive", "tag"};
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public ApiConfig() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApiConfig{id=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(LJ[this.LIZIZ]);
        sb.append(", actionId=");
        sb.append(this.LIZJ);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public ApiConfig(String str, String str2, int i, int i2) {
        this.LIZ = str;
        this.LIZLLL = str2;
        this.LIZIZ = i2;
        this.LIZJ = i;
    }
}
