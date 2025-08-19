package com.ss.android.ugc.aweme.task.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RewardInfo {

    @SerializedName("icon")
    public final String icon;

    @SerializedName("reward_amount")
    public final Integer rewardAmount;

    @SerializedName("reward_desc")
    public final String rewardDesc;

    @SerializedName("reward_type")
    public final Integer rewardType;

    public final RewardInfo copy(Integer num, Integer num2, String str, String str2) {
        return new RewardInfo(num, num2, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RewardInfo)) {
            return false;
        }
        RewardInfo rewardInfo = (RewardInfo) obj;
        return Intrinsics.areEqual(this.rewardAmount, rewardInfo.rewardAmount) && Intrinsics.areEqual(this.rewardType, rewardInfo.rewardType) && Intrinsics.areEqual(this.rewardDesc, rewardInfo.rewardDesc) && Intrinsics.areEqual(this.icon, rewardInfo.icon);
    }

    public int hashCode() {
        Integer num = this.rewardAmount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.rewardType;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.rewardDesc;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.icon;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RewardInfo(rewardAmount=");
        sb.append(this.rewardAmount);
        sb.append(", rewardType=");
        sb.append(this.rewardType);
        sb.append(", rewardDesc=");
        sb.append(this.rewardDesc);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Integer getRewardAmount() {
        return this.rewardAmount;
    }

    public final String getRewardDesc() {
        return this.rewardDesc;
    }

    public final Integer getRewardType() {
        return this.rewardType;
    }

    public RewardInfo() {
        this(null, 0, null, null);
    }

    public RewardInfo(Integer num, Integer num2, String str, String str2) {
        this.rewardAmount = num;
        this.rewardType = num2;
        this.rewardDesc = str;
        this.icon = str2;
    }
}
