package com.ss.android.ugc.aweme.task.tribute.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PayTributeTokenData {

    @SerializedName("cross_tokens")
    public final List<String> crossTokens;

    public final PayTributeTokenData copy(List<String> list) {
        return new PayTributeTokenData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PayTributeTokenData) && Intrinsics.areEqual(this.crossTokens, ((PayTributeTokenData) obj).crossTokens);
    }

    public int hashCode() {
        List<String> list = this.crossTokens;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PayTributeTokenData(crossTokens=");
        sb.append(this.crossTokens);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getCrossTokens() {
        return this.crossTokens;
    }

    public PayTributeTokenData() {
        this(null);
    }

    public PayTributeTokenData(List<String> list) {
        this.crossTokens = list;
    }
}
