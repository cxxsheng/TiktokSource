package com.bytedance.android.shopping.mall.homepage.card.flexible.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class Extra {

    @SerializedName("is_ad")
    public final Boolean isAd;

    @SerializedName("recommend_info")
    public final String recommendInfo;

    public final Extra copy(String str, Boolean bool) {
        return new Extra(str, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Extra)) {
            return false;
        }
        Extra extra = (Extra) obj;
        return Intrinsics.areEqual(this.recommendInfo, extra.recommendInfo) && Intrinsics.areEqual(this.isAd, extra.isAd);
    }

    public int hashCode() {
        String str = this.recommendInfo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isAd;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra(recommendInfo=");
        sb.append(this.recommendInfo);
        sb.append(", isAd=");
        sb.append(this.isAd);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    public final Boolean isAd() {
        return this.isAd;
    }

    public Extra() {
        this(null, null);
    }

    public Extra(String str, Boolean bool) {
        this.recommendInfo = str;
        this.isAd = bool;
    }
}
