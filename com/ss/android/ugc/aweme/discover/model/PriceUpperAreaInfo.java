package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PriceUpperAreaInfo implements Serializable {

    @SerializedName("info")
    public final TextConfig info;

    public final PriceUpperAreaInfo copy(TextConfig textConfig) {
        return new PriceUpperAreaInfo(textConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PriceUpperAreaInfo) && Intrinsics.areEqual(this.info, ((PriceUpperAreaInfo) obj).info);
    }

    public int hashCode() {
        TextConfig textConfig = this.info;
        if (textConfig == null) {
            return 0;
        }
        return textConfig.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PriceUpperAreaInfo(info=");
        sb.append(this.info);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TextConfig getInfo() {
        return this.info;
    }

    public PriceUpperAreaInfo() {
        this(null);
    }

    public PriceUpperAreaInfo(TextConfig textConfig) {
        this.info = textConfig;
    }
}
