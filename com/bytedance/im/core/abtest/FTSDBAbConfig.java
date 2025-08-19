package com.bytedance.im.core.abtest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FTSDBAbConfig {

    @SerializedName("fts_version")
    public final int LIZ;

    @SerializedName("tokenizer")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FTSDBAbConfig)) {
            return false;
        }
        FTSDBAbConfig fTSDBAbConfig = (FTSDBAbConfig) obj;
        return this.LIZ == fTSDBAbConfig.LIZ && Intrinsics.areEqual(this.LIZIZ, fTSDBAbConfig.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FTSDBAbConfig(version=");
        sb.append(this.LIZ);
        sb.append(", tokenizer=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public FTSDBAbConfig() {
        this(4, "mmicu");
    }

    public FTSDBAbConfig(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
