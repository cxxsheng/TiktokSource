package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinPendantConfCenterLottie {

    @SerializedName("zip_md_5")
    public final String zipMd5;

    @SerializedName("zip_url")
    public final String zipUrl;

    public final CoinPendantConfCenterLottie copy(String str, String str2) {
        return new CoinPendantConfCenterLottie(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinPendantConfCenterLottie)) {
            return false;
        }
        CoinPendantConfCenterLottie coinPendantConfCenterLottie = (CoinPendantConfCenterLottie) obj;
        return Intrinsics.areEqual(this.zipUrl, coinPendantConfCenterLottie.zipUrl) && Intrinsics.areEqual(this.zipMd5, coinPendantConfCenterLottie.zipMd5);
    }

    public int hashCode() {
        String str = this.zipUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.zipMd5;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getZipMd5() {
        return this.zipMd5;
    }

    public final String getZipUrl() {
        return this.zipUrl;
    }

    public CoinPendantConfCenterLottie() {
        this(null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinPendantConfCenterLottie(url=");
        sb.append(this.zipUrl);
        sb.append(", md5=");
        sb.append(this.zipMd5);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public CoinPendantConfCenterLottie(String str, String str2) {
        this.zipUrl = str;
        this.zipMd5 = str2;
    }
}
