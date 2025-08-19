package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinPendantConfSeparateText {

    @SerializedName("content_prefix")
    public final String contentPrefix;

    @SerializedName("content_suffix")
    public final String contentSuffix;

    @SerializedName("need_bold")
    public final Boolean needBold;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("text_size")
    public final Integer textSize;

    public final CoinPendantConfSeparateText copy(String str, String str2, Integer num, String str3, Boolean bool) {
        return new CoinPendantConfSeparateText(str, str2, num, str3, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinPendantConfSeparateText)) {
            return false;
        }
        CoinPendantConfSeparateText coinPendantConfSeparateText = (CoinPendantConfSeparateText) obj;
        return Intrinsics.areEqual(this.contentPrefix, coinPendantConfSeparateText.contentPrefix) && Intrinsics.areEqual(this.contentSuffix, coinPendantConfSeparateText.contentSuffix) && Intrinsics.areEqual(this.textSize, coinPendantConfSeparateText.textSize) && Intrinsics.areEqual(this.textColor, coinPendantConfSeparateText.textColor) && Intrinsics.areEqual(this.needBold, coinPendantConfSeparateText.needBold);
    }

    public int hashCode() {
        String str = this.contentPrefix;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contentSuffix;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.textSize;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.textColor;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.needBold;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String getContentPrefix() {
        return this.contentPrefix;
    }

    public final String getContentSuffix() {
        return this.contentSuffix;
    }

    public final Boolean getNeedBold() {
        return this.needBold;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final Integer getTextSize() {
        return this.textSize;
    }

    public CoinPendantConfSeparateText() {
        this(null, null, 14, null, Boolean.TRUE);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinPendantConfSeparateText(contentPrefix=");
        sb.append(this.contentPrefix);
        sb.append(", contentSuffix=");
        sb.append(this.contentSuffix);
        sb.append(", textSize=");
        sb.append(this.textSize);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public CoinPendantConfSeparateText(String str, String str2, Integer num, String str3, Boolean bool) {
        this.contentPrefix = str;
        this.contentSuffix = str2;
        this.textSize = num;
        this.textColor = str3;
        this.needBold = bool;
    }
}
