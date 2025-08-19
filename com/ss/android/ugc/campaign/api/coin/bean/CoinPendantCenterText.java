package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinPendantCenterText {

    @SerializedName("permanent_sub_title")
    public final CoinPendantConfCenterText permanentSubTitle;

    @SerializedName("permanent_title")
    public final CoinPendantConfCenterText permanentTitle;

    @SerializedName("sub_title")
    public final CoinPendantConfCenterText subTitle;

    @SerializedName("text_margin")
    public final int textMargin;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final CoinPendantConfCenterText title;

    public final CoinPendantCenterText copy(CoinPendantConfCenterText coinPendantConfCenterText, CoinPendantConfCenterText coinPendantConfCenterText2, CoinPendantConfCenterText coinPendantConfCenterText3, CoinPendantConfCenterText coinPendantConfCenterText4, int i) {
        return new CoinPendantCenterText(coinPendantConfCenterText, coinPendantConfCenterText2, coinPendantConfCenterText3, coinPendantConfCenterText4, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinPendantCenterText)) {
            return false;
        }
        CoinPendantCenterText coinPendantCenterText = (CoinPendantCenterText) obj;
        return Intrinsics.areEqual(this.title, coinPendantCenterText.title) && Intrinsics.areEqual(this.subTitle, coinPendantCenterText.subTitle) && Intrinsics.areEqual(this.permanentTitle, coinPendantCenterText.permanentTitle) && Intrinsics.areEqual(this.permanentSubTitle, coinPendantCenterText.permanentSubTitle) && this.textMargin == coinPendantCenterText.textMargin;
    }

    public int hashCode() {
        CoinPendantConfCenterText coinPendantConfCenterText = this.title;
        int iHashCode = (coinPendantConfCenterText == null ? 0 : coinPendantConfCenterText.hashCode()) * 31;
        CoinPendantConfCenterText coinPendantConfCenterText2 = this.subTitle;
        int iHashCode2 = (iHashCode + (coinPendantConfCenterText2 == null ? 0 : coinPendantConfCenterText2.hashCode())) * 31;
        CoinPendantConfCenterText coinPendantConfCenterText3 = this.permanentTitle;
        int iHashCode3 = (iHashCode2 + (coinPendantConfCenterText3 == null ? 0 : coinPendantConfCenterText3.hashCode())) * 31;
        CoinPendantConfCenterText coinPendantConfCenterText4 = this.permanentSubTitle;
        return ((iHashCode3 + (coinPendantConfCenterText4 != null ? coinPendantConfCenterText4.hashCode() : 0)) * 31) + this.textMargin;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinPendantCenterText(title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", permanentTitle=");
        sb.append(this.permanentTitle);
        sb.append(", permanentSubTitle=");
        sb.append(this.permanentSubTitle);
        sb.append(", textMargin=");
        sb.append(this.textMargin);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CoinPendantConfCenterText getPermanentSubTitle() {
        return this.permanentSubTitle;
    }

    public final CoinPendantConfCenterText getPermanentTitle() {
        return this.permanentTitle;
    }

    public final CoinPendantConfCenterText getSubTitle() {
        return this.subTitle;
    }

    public final int getTextMargin() {
        return this.textMargin;
    }

    public final CoinPendantConfCenterText getTitle() {
        return this.title;
    }

    public CoinPendantCenterText() {
        this(null, null, null, null, 0);
    }

    public CoinPendantCenterText(CoinPendantConfCenterText coinPendantConfCenterText, CoinPendantConfCenterText coinPendantConfCenterText2, CoinPendantConfCenterText coinPendantConfCenterText3, CoinPendantConfCenterText coinPendantConfCenterText4, int i) {
        this.title = coinPendantConfCenterText;
        this.subTitle = coinPendantConfCenterText2;
        this.permanentTitle = coinPendantConfCenterText3;
        this.permanentSubTitle = coinPendantConfCenterText4;
        this.textMargin = i;
    }
}
