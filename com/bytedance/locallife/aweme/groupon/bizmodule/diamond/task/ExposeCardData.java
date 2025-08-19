package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ExposeCardData {

    @SerializedName("expose_data")
    public final ExposeCardParams exposeData;

    public final ExposeCardData copy(ExposeCardParams exposeCardParams) {
        return new ExposeCardData(exposeCardParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ExposeCardData) && Intrinsics.areEqual(this.exposeData, ((ExposeCardData) obj).exposeData);
    }

    public int hashCode() {
        ExposeCardParams exposeCardParams = this.exposeData;
        if (exposeCardParams == null) {
            return 0;
        }
        return exposeCardParams.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExposeCardData(exposeData=");
        sb.append(this.exposeData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ExposeCardParams getExposeData() {
        return this.exposeData;
    }

    public ExposeCardData() {
        this(null);
    }

    public ExposeCardData(ExposeCardParams exposeCardParams) {
        this.exposeData = exposeCardParams;
    }
}
