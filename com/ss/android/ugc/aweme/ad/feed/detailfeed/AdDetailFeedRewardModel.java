package com.ss.android.ugc.aweme.ad.feed.detailfeed;

import X.C19O1;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdDetailFeedRewardModel implements Serializable {
    public static final C19O1 Companion = new Object() { // from class: X.19O1
    };

    @SerializedName("ad_count")
    public int adCount;

    @SerializedName("ad_from")
    public final String adFrom;

    @SerializedName("creator_id")
    public final String creatorId;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public DrawAdExtraModel extra;

    @SerializedName("need_reward")
    public boolean needReward;

    @SerializedName("real_reward_time")
    public Integer realRewardTime;

    @SerializedName("reward_amount")
    public Integer rewardAmount;

    @SerializedName("reward_type")
    public final int rewardType;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("share_time")
    public Integer shareTime;

    @SerializedName("task_key")
    public String taskKey;

    @SerializedName("token")
    public String token;

    @SerializedName("view_time")
    public Integer viewTime;

    public final AdDetailFeedRewardModel copy(String str, String str2, int i, int i2, Integer num, Integer num2, Integer num3, Integer num4, boolean z, String str3, String str4, String enterFrom, DrawAdExtraModel drawAdExtraModel, String str5) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new AdDetailFeedRewardModel(str, str2, i, i2, num, num2, num3, num4, z, str3, str4, enterFrom, drawAdExtraModel, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdDetailFeedRewardModel)) {
            return false;
        }
        AdDetailFeedRewardModel adDetailFeedRewardModel = (AdDetailFeedRewardModel) obj;
        return Intrinsics.areEqual(this.adFrom, adDetailFeedRewardModel.adFrom) && Intrinsics.areEqual(this.creatorId, adDetailFeedRewardModel.creatorId) && this.rewardType == adDetailFeedRewardModel.rewardType && this.adCount == adDetailFeedRewardModel.adCount && Intrinsics.areEqual(this.rewardAmount, adDetailFeedRewardModel.rewardAmount) && Intrinsics.areEqual(this.viewTime, adDetailFeedRewardModel.viewTime) && Intrinsics.areEqual(this.realRewardTime, adDetailFeedRewardModel.realRewardTime) && Intrinsics.areEqual(this.shareTime, adDetailFeedRewardModel.shareTime) && this.needReward == adDetailFeedRewardModel.needReward && Intrinsics.areEqual(this.taskKey, adDetailFeedRewardModel.taskKey) && Intrinsics.areEqual(this.scene, adDetailFeedRewardModel.scene) && Intrinsics.areEqual(this.enterFrom, adDetailFeedRewardModel.enterFrom) && Intrinsics.areEqual(this.extra, adDetailFeedRewardModel.extra) && Intrinsics.areEqual(this.token, adDetailFeedRewardModel.token);
    }

    public int hashCode() {
        String str = this.adFrom;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.creatorId;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.rewardType) * 31) + this.adCount) * 31;
        Integer num = this.rewardAmount;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.viewTime;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.realRewardTime;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.shareTime;
        int iHashCode6 = (((iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31) + (this.needReward ? 1231 : 1237)) * 31;
        String str3 = this.taskKey;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.scene;
        int iHashCode8 = (((iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.enterFrom.hashCode()) * 31;
        DrawAdExtraModel drawAdExtraModel = this.extra;
        int iHashCode9 = (iHashCode8 + (drawAdExtraModel == null ? 0 : drawAdExtraModel.hashCode())) * 31;
        String str5 = this.token;
        return iHashCode9 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "AdDetailFeedRewardModel(adFrom=" + this.adFrom + ", creatorId=" + this.creatorId + ", rewardType=" + this.rewardType + ", adCount=" + this.adCount + ", rewardAmount=" + this.rewardAmount + ", viewTime=" + this.viewTime + ", realRewardTime=" + this.realRewardTime + ", shareTime=" + this.shareTime + ", needReward=" + this.needReward + ", taskKey=" + this.taskKey + ", scene=" + this.scene + ", enterFrom=" + this.enterFrom + ", extra=" + this.extra + ", token=" + this.token + ')';
    }

    public final int getAdCount() {
        return this.adCount;
    }

    public final String getAdFrom() {
        return this.adFrom;
    }

    public final String getCreatorId() {
        return this.creatorId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final DrawAdExtraModel getExtra() {
        return this.extra;
    }

    public final boolean getNeedReward() {
        return this.needReward;
    }

    public final Integer getRealRewardTime() {
        return this.realRewardTime;
    }

    public final Integer getRewardAmount() {
        return this.rewardAmount;
    }

    public final int getRewardType() {
        return this.rewardType;
    }

    public final String getScene() {
        return this.scene;
    }

    public final Integer getShareTime() {
        return this.shareTime;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public final String getToken() {
        return this.token;
    }

    public final Integer getViewTime() {
        return this.viewTime;
    }

    public final boolean isV2() {
        if (this.rewardType >= 3) {
            return true;
        }
        return false;
    }

    public final boolean isV3() {
        if (this.rewardType == 4) {
            return true;
        }
        return false;
    }

    public AdDetailFeedRewardModel() {
        this(null, null, 1, 0, 0, 0, 0, 0, true, null, null, "", null, null);
    }

    public final boolean isShoppingV2() {
        ClientExtraModel clientExtra;
        DrawAdExtraModel drawAdExtraModel = this.extra;
        if (drawAdExtraModel == null || (clientExtra = drawAdExtraModel.getClientExtra()) == null || !clientExtra.getEnableOrganicContent()) {
            return false;
        }
        return true;
    }

    public final boolean isValid() {
        String str = this.adFrom;
        if (str != null && str.length() != 0 && this.adCount > 0) {
            return true;
        }
        return false;
    }

    public final void setAdCount(int i) {
        this.adCount = i;
    }

    public final void setExtra(DrawAdExtraModel drawAdExtraModel) {
        this.extra = drawAdExtraModel;
    }

    public final void setNeedReward(boolean z) {
        this.needReward = z;
    }

    public final void setRealRewardTime(Integer num) {
        this.realRewardTime = num;
    }

    public final void setRewardAmount(Integer num) {
        this.rewardAmount = num;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setShareTime(Integer num) {
        this.shareTime = num;
    }

    public final void setTaskKey(String str) {
        this.taskKey = str;
    }

    public final void setToken(String str) {
        this.token = str;
    }

    public final void setViewTime(Integer num) {
        this.viewTime = num;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public AdDetailFeedRewardModel(String str, String str2, int i, int i2, Integer num, Integer num2, Integer num3, Integer num4, boolean z, String str3, String str4, String enterFrom, DrawAdExtraModel drawAdExtraModel, String str5) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.adFrom = str;
        this.creatorId = str2;
        this.rewardType = i;
        this.adCount = i2;
        this.rewardAmount = num;
        this.viewTime = num2;
        this.realRewardTime = num3;
        this.shareTime = num4;
        this.needReward = z;
        this.taskKey = str3;
        this.scene = str4;
        this.enterFrom = enterFrom;
        this.extra = drawAdExtraModel;
        this.token = str5;
    }
}
