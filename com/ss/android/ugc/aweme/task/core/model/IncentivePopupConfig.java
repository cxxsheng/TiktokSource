package com.ss.android.ugc.aweme.task.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IncentivePopupConfig {

    @SerializedName("button")
    public final ButtonInfo buttonInfo;

    @SerializedName("pic")
    public final String pic;

    @SerializedName("reward_info")
    public final RewardInfo rewardInfo;

    @SerializedName("sub_title")
    public final String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final IncentivePopupConfig copy(String str, String str2, String str3, ButtonInfo buttonInfo, RewardInfo rewardInfo) {
        return new IncentivePopupConfig(str, str2, str3, buttonInfo, rewardInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IncentivePopupConfig)) {
            return false;
        }
        IncentivePopupConfig incentivePopupConfig = (IncentivePopupConfig) obj;
        return Intrinsics.areEqual(this.title, incentivePopupConfig.title) && Intrinsics.areEqual(this.subTitle, incentivePopupConfig.subTitle) && Intrinsics.areEqual(this.pic, incentivePopupConfig.pic) && Intrinsics.areEqual(this.buttonInfo, incentivePopupConfig.buttonInfo) && Intrinsics.areEqual(this.rewardInfo, incentivePopupConfig.rewardInfo);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pic;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ButtonInfo buttonInfo = this.buttonInfo;
        int iHashCode4 = (iHashCode3 + (buttonInfo == null ? 0 : buttonInfo.hashCode())) * 31;
        RewardInfo rewardInfo = this.rewardInfo;
        return iHashCode4 + (rewardInfo != null ? rewardInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentivePopupConfig(title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", pic=");
        sb.append(this.pic);
        sb.append(", buttonInfo=");
        sb.append(this.buttonInfo);
        sb.append(", rewardInfo=");
        sb.append(this.rewardInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ButtonInfo getButtonInfo() {
        return this.buttonInfo;
    }

    public final String getPic() {
        return this.pic;
    }

    public final RewardInfo getRewardInfo() {
        return this.rewardInfo;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public IncentivePopupConfig() {
        this(null, null, null, null, null);
    }

    public IncentivePopupConfig(String str, String str2, String str3, ButtonInfo buttonInfo, RewardInfo rewardInfo) {
        this.title = str;
        this.subTitle = str2;
        this.pic = str3;
        this.buttonInfo = buttonInfo;
        this.rewardInfo = rewardInfo;
    }
}
