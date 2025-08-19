package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinPendantConfCenterPicture {
    public final int defaultImageRes;

    @SerializedName("height")
    public final Integer height;

    @SerializedName("url")
    public final String url;

    @SerializedName("width")
    public final Integer width;

    public final CoinPendantConfCenterPicture copy(String str, Integer num, Integer num2, int i) {
        return new CoinPendantConfCenterPicture(str, num, num2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinPendantConfCenterPicture)) {
            return false;
        }
        CoinPendantConfCenterPicture coinPendantConfCenterPicture = (CoinPendantConfCenterPicture) obj;
        return Intrinsics.areEqual(this.url, coinPendantConfCenterPicture.url) && Intrinsics.areEqual(this.width, coinPendantConfCenterPicture.width) && Intrinsics.areEqual(this.height, coinPendantConfCenterPicture.height) && this.defaultImageRes == coinPendantConfCenterPicture.defaultImageRes;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.width;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.defaultImageRes;
    }

    public final int getDefaultImageRes() {
        return this.defaultImageRes;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public CoinPendantConfCenterPicture() {
        this(null, 0, 0, 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinPendantConfCenterPicture(url=");
        sb.append(this.url);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public CoinPendantConfCenterPicture(String str, Integer num, Integer num2, int i) {
        this.url = str;
        this.width = num;
        this.height = num2;
        this.defaultImageRes = i;
    }
}
