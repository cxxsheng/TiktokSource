package com.ss.android.ugc.aweme.ad.feed.detailfeed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DrawAdExtraModel implements Serializable {

    @SerializedName("ad_session")
    public final String adSession;

    @SerializedName("client_extra")
    public final ClientExtraModel clientExtra;

    @SerializedName("expect_reward_time")
    public final Integer expectRewardTime;

    @SerializedName("grand_reward")
    public final GrandRewardModel grandReward;

    @SerializedName("max_reward_limit")
    public final int maxReward;

    @SerializedName("next_round_second")
    public final int roundSecond;

    @SerializedName("toast_max_reward_tip")
    public final int toastMaxRewardTip;

    @SerializedName("today_reward_amount")
    public final int todayRewardAmount;

    @SerializedName("wallet_amount")
    public final int walletAmount;

    public final DrawAdExtraModel copy(Integer num, int i, int i2, int i3, int i4, ClientExtraModel clientExtraModel, GrandRewardModel grandRewardModel, int i5, String str) {
        return new DrawAdExtraModel(num, i, i2, i3, i4, clientExtraModel, grandRewardModel, i5, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawAdExtraModel)) {
            return false;
        }
        DrawAdExtraModel drawAdExtraModel = (DrawAdExtraModel) obj;
        return Intrinsics.areEqual(this.expectRewardTime, drawAdExtraModel.expectRewardTime) && this.todayRewardAmount == drawAdExtraModel.todayRewardAmount && this.roundSecond == drawAdExtraModel.roundSecond && this.maxReward == drawAdExtraModel.maxReward && this.walletAmount == drawAdExtraModel.walletAmount && Intrinsics.areEqual(this.clientExtra, drawAdExtraModel.clientExtra) && Intrinsics.areEqual(this.grandReward, drawAdExtraModel.grandReward) && this.toastMaxRewardTip == drawAdExtraModel.toastMaxRewardTip && Intrinsics.areEqual(this.adSession, drawAdExtraModel.adSession);
    }

    public int hashCode() {
        Integer num = this.expectRewardTime;
        int iHashCode = (((((((((num == null ? 0 : num.hashCode()) * 31) + this.todayRewardAmount) * 31) + this.roundSecond) * 31) + this.maxReward) * 31) + this.walletAmount) * 31;
        ClientExtraModel clientExtraModel = this.clientExtra;
        int iHashCode2 = (iHashCode + (clientExtraModel == null ? 0 : clientExtraModel.hashCode())) * 31;
        GrandRewardModel grandRewardModel = this.grandReward;
        int iHashCode3 = (((iHashCode2 + (grandRewardModel == null ? 0 : grandRewardModel.hashCode())) * 31) + this.toastMaxRewardTip) * 31;
        String str = this.adSession;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawAdExtraModel(expectRewardTime=");
        sb.append(this.expectRewardTime);
        sb.append(", todayRewardAmount=");
        sb.append(this.todayRewardAmount);
        sb.append(", roundSecond=");
        sb.append(this.roundSecond);
        sb.append(", maxReward=");
        sb.append(this.maxReward);
        sb.append(", walletAmount=");
        sb.append(this.walletAmount);
        sb.append(", clientExtra=");
        sb.append(this.clientExtra);
        sb.append(", grandReward=");
        sb.append(this.grandReward);
        sb.append(", toastMaxRewardTip=");
        sb.append(this.toastMaxRewardTip);
        sb.append(", adSession=");
        sb.append(this.adSession);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAdSession() {
        return this.adSession;
    }

    public final ClientExtraModel getClientExtra() {
        return this.clientExtra;
    }

    public final Integer getExpectRewardTime() {
        return this.expectRewardTime;
    }

    public final GrandRewardModel getGrandReward() {
        return this.grandReward;
    }

    public final int getMaxReward() {
        return this.maxReward;
    }

    public final int getRoundSecond() {
        return this.roundSecond;
    }

    public final int getToastMaxRewardTip() {
        return this.toastMaxRewardTip;
    }

    public final int getTodayRewardAmount() {
        return this.todayRewardAmount;
    }

    public final int getWalletAmount() {
        return this.walletAmount;
    }

    public DrawAdExtraModel() {
        this(null, 0, 0, 0, 0, null, null, 0, null);
    }

    public DrawAdExtraModel(Integer num, int i, int i2, int i3, int i4, ClientExtraModel clientExtraModel, GrandRewardModel grandRewardModel, int i5, String str) {
        this.expectRewardTime = num;
        this.todayRewardAmount = i;
        this.roundSecond = i2;
        this.maxReward = i3;
        this.walletAmount = i4;
        this.clientExtra = clientExtraModel;
        this.grandReward = grandRewardModel;
        this.toastMaxRewardTip = i5;
        this.adSession = str;
    }
}
