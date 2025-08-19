package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinPendantConfBottomArea {

    @SerializedName("bubble_show_seconds")
    public final Integer bubbleShowSeconds;

    @SerializedName("bubble_title")
    public final CoinPendantConfSeparateText bubbleTitle;

    public final CoinPendantConfBottomArea copy(CoinPendantConfSeparateText coinPendantConfSeparateText, Integer num) {
        return new CoinPendantConfBottomArea(coinPendantConfSeparateText, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinPendantConfBottomArea)) {
            return false;
        }
        CoinPendantConfBottomArea coinPendantConfBottomArea = (CoinPendantConfBottomArea) obj;
        return Intrinsics.areEqual(this.bubbleTitle, coinPendantConfBottomArea.bubbleTitle) && Intrinsics.areEqual(this.bubbleShowSeconds, coinPendantConfBottomArea.bubbleShowSeconds);
    }

    public int hashCode() {
        CoinPendantConfSeparateText coinPendantConfSeparateText = this.bubbleTitle;
        int iHashCode = (coinPendantConfSeparateText == null ? 0 : coinPendantConfSeparateText.hashCode()) * 31;
        Integer num = this.bubbleShowSeconds;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final Integer getBubbleShowSeconds() {
        return this.bubbleShowSeconds;
    }

    public final CoinPendantConfSeparateText getBubbleTitle() {
        return this.bubbleTitle;
    }

    public CoinPendantConfBottomArea() {
        this(null, 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinPendantConfBottomArea(bubbleTitle=");
        sb.append(this.bubbleTitle);
        sb.append(", bubbleShowSeconds=");
        sb.append(this.bubbleShowSeconds);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public CoinPendantConfBottomArea(CoinPendantConfSeparateText coinPendantConfSeparateText, Integer num) {
        this.bubbleTitle = coinPendantConfSeparateText;
        this.bubbleShowSeconds = num;
    }
}
