package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinPendantConfAmount {

    @SerializedName("current_count")
    public final Integer currentCount;

    @SerializedName("icon_text")
    public final String iconText;

    @SerializedName("increase_count")
    public final Integer increaseCount;

    @SerializedName("reward_amount_type")
    public final Integer rewardAmountType;

    @SerializedName("show_position")
    public final Integer showPosition;

    public final CoinPendantConfAmount copy(String str, Integer num, Integer num2, Integer num3, Integer num4) {
        return new CoinPendantConfAmount(str, num, num2, num3, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinPendantConfAmount)) {
            return false;
        }
        CoinPendantConfAmount coinPendantConfAmount = (CoinPendantConfAmount) obj;
        return Intrinsics.areEqual(this.iconText, coinPendantConfAmount.iconText) && Intrinsics.areEqual(this.currentCount, coinPendantConfAmount.currentCount) && Intrinsics.areEqual(this.increaseCount, coinPendantConfAmount.increaseCount) && Intrinsics.areEqual(this.rewardAmountType, coinPendantConfAmount.rewardAmountType) && Intrinsics.areEqual(this.showPosition, coinPendantConfAmount.showPosition);
    }

    public int hashCode() {
        String str = this.iconText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.currentCount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.increaseCount;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.rewardAmountType;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.showPosition;
        return iHashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public final Integer getCurrentCount() {
        return this.currentCount;
    }

    public final String getIconText() {
        return this.iconText;
    }

    public final Integer getIncreaseCount() {
        return this.increaseCount;
    }

    public final Integer getRewardAmountType() {
        return this.rewardAmountType;
    }

    public final Integer getShowPosition() {
        return this.showPosition;
    }

    public CoinPendantConfAmount() {
        this(null, 0, 0, 0, 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinPendantConfAmount(iconText=");
        sb.append(this.iconText);
        sb.append(", currentCount=");
        sb.append(this.currentCount);
        sb.append(", increaseCount=");
        sb.append(this.increaseCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public CoinPendantConfAmount(String str, Integer num, Integer num2, Integer num3, Integer num4) {
        this.iconText = str;
        this.currentCount = num;
        this.increaseCount = num2;
        this.rewardAmountType = num3;
        this.showPosition = num4;
    }
}
