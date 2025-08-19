package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinPendantConfCenterText {

    @SerializedName("need_bold")
    public final Boolean needBold;

    @SerializedName("text")
    public String text;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("text_size")
    public final Integer textSize;

    public final CoinPendantConfCenterText copy(String str, Integer num, String str2, Boolean bool) {
        return new CoinPendantConfCenterText(str, num, str2, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinPendantConfCenterText)) {
            return false;
        }
        CoinPendantConfCenterText coinPendantConfCenterText = (CoinPendantConfCenterText) obj;
        return Intrinsics.areEqual(this.text, coinPendantConfCenterText.text) && Intrinsics.areEqual(this.textSize, coinPendantConfCenterText.textSize) && Intrinsics.areEqual(this.textColor, coinPendantConfCenterText.textColor) && Intrinsics.areEqual(this.needBold, coinPendantConfCenterText.needBold);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.textSize;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.textColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.needBold;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean getNeedBold() {
        return this.needBold;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final Integer getTextSize() {
        return this.textSize;
    }

    public CoinPendantConfCenterText() {
        this(null, 14, null, Boolean.FALSE);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinPendantConfCenterText(text=");
        sb.append(this.text);
        sb.append(", textSize=");
        sb.append(this.textSize);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setText(String str) {
        this.text = str;
    }

    public CoinPendantConfCenterText(String str, Integer num, String str2, Boolean bool) {
        this.text = str;
        this.textSize = num;
        this.textColor = str2;
        this.needBold = bool;
    }
}
