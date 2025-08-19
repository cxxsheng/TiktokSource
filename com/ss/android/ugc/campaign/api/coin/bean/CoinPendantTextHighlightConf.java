package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinPendantTextHighlightConf {

    @SerializedName("need_bold")
    public final Boolean needBold;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("text_size")
    public final Integer textSize;

    @SerializedName("text_value")
    public final String textValue;

    public final CoinPendantTextHighlightConf copy(String str, Integer num, String str2, Boolean bool) {
        return new CoinPendantTextHighlightConf(str, num, str2, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinPendantTextHighlightConf)) {
            return false;
        }
        CoinPendantTextHighlightConf coinPendantTextHighlightConf = (CoinPendantTextHighlightConf) obj;
        return Intrinsics.areEqual(this.textValue, coinPendantTextHighlightConf.textValue) && Intrinsics.areEqual(this.textSize, coinPendantTextHighlightConf.textSize) && Intrinsics.areEqual(this.textColor, coinPendantTextHighlightConf.textColor) && Intrinsics.areEqual(this.needBold, coinPendantTextHighlightConf.needBold);
    }

    public int hashCode() {
        String str = this.textValue;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.textSize;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.textColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.needBold;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinPendantTextHighlightConf(textValue=");
        sb.append(this.textValue);
        sb.append(", textSize=");
        sb.append(this.textSize);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", needBold=");
        sb.append(this.needBold);
        sb.append(')');
        return StringBuilderCache.release(sb);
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

    public final String getTextValue() {
        return this.textValue;
    }

    public CoinPendantTextHighlightConf() {
        this(null, 14, null, Boolean.FALSE);
    }

    public CoinPendantTextHighlightConf(String str, Integer num, String str2, Boolean bool) {
        this.textValue = str;
        this.textSize = num;
        this.textColor = str2;
        this.needBold = bool;
    }
}
