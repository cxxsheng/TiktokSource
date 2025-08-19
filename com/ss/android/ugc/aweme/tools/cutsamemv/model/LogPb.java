package com.ss.android.ugc.aweme.tools.cutsamemv.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LogPb implements Serializable {

    @SerializedName("impr_id")
    public final String imprId;

    public final LogPb copy(String str) {
        return new LogPb(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LogPb) && Intrinsics.areEqual(this.imprId, ((LogPb) obj).imprId);
    }

    public int hashCode() {
        String str = this.imprId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogPb(imprId=");
        sb.append(this.imprId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getImprId() {
        return this.imprId;
    }

    public LogPb() {
        this(null);
    }

    public LogPb(String str) {
        this.imprId = str;
    }
}
