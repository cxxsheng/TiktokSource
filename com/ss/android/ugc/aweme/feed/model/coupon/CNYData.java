package com.ss.android.ugc.aweme.feed.model.coupon;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CNYData implements Serializable {

    @SerializedName("CNY")
    public final CNYBalance cnyData;

    public final CNYData copy(CNYBalance cNYBalance) {
        return new CNYData(cNYBalance);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CNYData) && Intrinsics.areEqual(this.cnyData, ((CNYData) obj).cnyData);
    }

    public int hashCode() {
        CNYBalance cNYBalance = this.cnyData;
        if (cNYBalance == null) {
            return 0;
        }
        return cNYBalance.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CNYData(cnyData=");
        sb.append(this.cnyData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CNYBalance getCnyData() {
        return this.cnyData;
    }

    public CNYData() {
        this(null);
    }

    public CNYData(CNYBalance cNYBalance) {
        this.cnyData = cNYBalance;
    }
}
