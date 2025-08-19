package com.ss.android.ugc.aweme.bigcard.exp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FamiliarFeedRecBtnConfig {

    @SerializedName("add_mate_btn_config")
    public final String addMateBtnConfig;

    @SerializedName("bottom_swipe_guide_text")
    public final String bottomSwipeGuideText;

    @SerializedName("cancel_follow_btn_config")
    public final String cancelFollowBtnConfig;

    @SerializedName("cancel_mate_btn_config")
    public final String cancelMateBtnConfig;

    @SerializedName("follow_back_btn_config")
    public final String followBackBtnConfig;

    @SerializedName("follow_btn_config")
    public final String followBtnText;

    public final FamiliarFeedRecBtnConfig copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new FamiliarFeedRecBtnConfig(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FamiliarFeedRecBtnConfig)) {
            return false;
        }
        FamiliarFeedRecBtnConfig familiarFeedRecBtnConfig = (FamiliarFeedRecBtnConfig) obj;
        return Intrinsics.areEqual(this.followBtnText, familiarFeedRecBtnConfig.followBtnText) && Intrinsics.areEqual(this.followBackBtnConfig, familiarFeedRecBtnConfig.followBackBtnConfig) && Intrinsics.areEqual(this.addMateBtnConfig, familiarFeedRecBtnConfig.addMateBtnConfig) && Intrinsics.areEqual(this.cancelFollowBtnConfig, familiarFeedRecBtnConfig.cancelFollowBtnConfig) && Intrinsics.areEqual(this.cancelMateBtnConfig, familiarFeedRecBtnConfig.cancelMateBtnConfig) && Intrinsics.areEqual(this.bottomSwipeGuideText, familiarFeedRecBtnConfig.bottomSwipeGuideText);
    }

    public int hashCode() {
        String str = this.followBtnText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.followBackBtnConfig;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.addMateBtnConfig;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cancelFollowBtnConfig;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cancelMateBtnConfig;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.bottomSwipeGuideText;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarFeedRecBtnConfig(followBtnText=");
        sb.append(this.followBtnText);
        sb.append(", followBackBtnConfig=");
        sb.append(this.followBackBtnConfig);
        sb.append(", addMateBtnConfig=");
        sb.append(this.addMateBtnConfig);
        sb.append(", cancelFollowBtnConfig=");
        sb.append(this.cancelFollowBtnConfig);
        sb.append(", cancelMateBtnConfig=");
        sb.append(this.cancelMateBtnConfig);
        sb.append(", bottomSwipeGuideText=");
        sb.append(this.bottomSwipeGuideText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAddMateBtnConfig() {
        return this.addMateBtnConfig;
    }

    public final String getBottomSwipeGuideText() {
        return this.bottomSwipeGuideText;
    }

    public final String getCancelFollowBtnConfig() {
        return this.cancelFollowBtnConfig;
    }

    public final String getCancelMateBtnConfig() {
        return this.cancelMateBtnConfig;
    }

    public final String getFollowBackBtnConfig() {
        return this.followBackBtnConfig;
    }

    public final String getFollowBtnText() {
        return this.followBtnText;
    }

    public FamiliarFeedRecBtnConfig() {
        this("关注", "回关", "加朋友", "忽略", "暂不添加", "上滑继续查看更多内容");
    }

    public FamiliarFeedRecBtnConfig(String str, String str2, String str3, String str4, String str5, String str6) {
        this.followBtnText = str;
        this.followBackBtnConfig = str2;
        this.addMateBtnConfig = str3;
        this.cancelFollowBtnConfig = str4;
        this.cancelMateBtnConfig = str5;
        this.bottomSwipeGuideText = str6;
    }
}
