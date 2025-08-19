package com.ss.android.ugc.aweme.homepage.api.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SocialSettingCenterData {

    @SerializedName("active_high_follow_result")
    public ActiveHighFollowResultSettings activeHighFollowResultSettings;

    @SerializedName("bubble_notice_settings")
    public BubbleNoticeSettings bubbleNoticeSettings;

    @SerializedName("follow_number_dot_display_settings")
    public FollowNumberDotDisplaySettings followNumberDotDisplaySettings;

    @SerializedName("follow_yellow_point_display_extend_settings")
    public FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings;

    @SerializedName("landing_follow_tab_settings")
    public LandingFollowTabSettings landingFollowTabSettings;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    @SerializedName("yellow_point_demotion_status_settings")
    public final YellowPointDemotionStatusSettings yellowDotDemotionStatusSettings;

    public final SocialSettingCenterData copy(int i, String str, FollowNumberDotDisplaySettings followNumberDotDisplaySettings, YellowPointDemotionStatusSettings yellowPointDemotionStatusSettings, LandingFollowTabSettings landingFollowTabSettings, BubbleNoticeSettings bubbleNoticeSettings, FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings, ActiveHighFollowResultSettings activeHighFollowResultSettings) {
        return new SocialSettingCenterData(i, str, followNumberDotDisplaySettings, yellowPointDemotionStatusSettings, landingFollowTabSettings, bubbleNoticeSettings, followYellowPointDisplayExtendSettings, activeHighFollowResultSettings);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SocialSettingCenterData)) {
            return false;
        }
        SocialSettingCenterData socialSettingCenterData = (SocialSettingCenterData) obj;
        return this.statusCode == socialSettingCenterData.statusCode && Intrinsics.areEqual(this.statusMsg, socialSettingCenterData.statusMsg) && Intrinsics.areEqual(this.followNumberDotDisplaySettings, socialSettingCenterData.followNumberDotDisplaySettings) && Intrinsics.areEqual(this.yellowDotDemotionStatusSettings, socialSettingCenterData.yellowDotDemotionStatusSettings) && Intrinsics.areEqual(this.landingFollowTabSettings, socialSettingCenterData.landingFollowTabSettings) && Intrinsics.areEqual(this.bubbleNoticeSettings, socialSettingCenterData.bubbleNoticeSettings) && Intrinsics.areEqual(this.followYellowPointDisplayExtendSettings, socialSettingCenterData.followYellowPointDisplayExtendSettings) && Intrinsics.areEqual(this.activeHighFollowResultSettings, socialSettingCenterData.activeHighFollowResultSettings);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        FollowNumberDotDisplaySettings followNumberDotDisplaySettings = this.followNumberDotDisplaySettings;
        int iHashCode2 = (iHashCode + (followNumberDotDisplaySettings == null ? 0 : followNumberDotDisplaySettings.hashCode())) * 31;
        YellowPointDemotionStatusSettings yellowPointDemotionStatusSettings = this.yellowDotDemotionStatusSettings;
        int iHashCode3 = (iHashCode2 + (yellowPointDemotionStatusSettings == null ? 0 : yellowPointDemotionStatusSettings.hashCode())) * 31;
        LandingFollowTabSettings landingFollowTabSettings = this.landingFollowTabSettings;
        int iHashCode4 = (iHashCode3 + (landingFollowTabSettings == null ? 0 : landingFollowTabSettings.hashCode())) * 31;
        BubbleNoticeSettings bubbleNoticeSettings = this.bubbleNoticeSettings;
        int iHashCode5 = (iHashCode4 + (bubbleNoticeSettings == null ? 0 : bubbleNoticeSettings.hashCode())) * 31;
        FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings = this.followYellowPointDisplayExtendSettings;
        int iHashCode6 = (iHashCode5 + (followYellowPointDisplayExtendSettings == null ? 0 : followYellowPointDisplayExtendSettings.hashCode())) * 31;
        ActiveHighFollowResultSettings activeHighFollowResultSettings = this.activeHighFollowResultSettings;
        return iHashCode6 + (activeHighFollowResultSettings != null ? activeHighFollowResultSettings.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialSettingCenterData(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", followNumberDotDisplaySettings=");
        sb.append(this.followNumberDotDisplaySettings);
        sb.append(", yellowDotDemotionStatusSettings=");
        sb.append(this.yellowDotDemotionStatusSettings);
        sb.append(", landingFollowTabSettings=");
        sb.append(this.landingFollowTabSettings);
        sb.append(", bubbleNoticeSettings=");
        sb.append(this.bubbleNoticeSettings);
        sb.append(", followYellowPointDisplayExtendSettings=");
        sb.append(this.followYellowPointDisplayExtendSettings);
        sb.append(", activeHighFollowResultSettings=");
        sb.append(this.activeHighFollowResultSettings);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ActiveHighFollowResultSettings getActiveHighFollowResultSettings() {
        return this.activeHighFollowResultSettings;
    }

    public final BubbleNoticeSettings getBubbleNoticeSettings() {
        return this.bubbleNoticeSettings;
    }

    public final FollowNumberDotDisplaySettings getFollowNumberDotDisplaySettings() {
        return this.followNumberDotDisplaySettings;
    }

    public final FollowYellowPointDisplayExtendSettings getFollowYellowPointDisplayExtendSettings() {
        return this.followYellowPointDisplayExtendSettings;
    }

    public final LandingFollowTabSettings getLandingFollowTabSettings() {
        return this.landingFollowTabSettings;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final YellowPointDemotionStatusSettings getYellowDotDemotionStatusSettings() {
        return this.yellowDotDemotionStatusSettings;
    }

    public SocialSettingCenterData() {
        this(0, "", null, null, null, null, null, null);
    }

    public final void setActiveHighFollowResultSettings(ActiveHighFollowResultSettings activeHighFollowResultSettings) {
        this.activeHighFollowResultSettings = activeHighFollowResultSettings;
    }

    public final void setBubbleNoticeSettings(BubbleNoticeSettings bubbleNoticeSettings) {
        this.bubbleNoticeSettings = bubbleNoticeSettings;
    }

    public final void setFollowNumberDotDisplaySettings(FollowNumberDotDisplaySettings followNumberDotDisplaySettings) {
        this.followNumberDotDisplaySettings = followNumberDotDisplaySettings;
    }

    public final void setFollowYellowPointDisplayExtendSettings(FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings) {
        this.followYellowPointDisplayExtendSettings = followYellowPointDisplayExtendSettings;
    }

    public final void setLandingFollowTabSettings(LandingFollowTabSettings landingFollowTabSettings) {
        this.landingFollowTabSettings = landingFollowTabSettings;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public SocialSettingCenterData(int i, String str, FollowNumberDotDisplaySettings followNumberDotDisplaySettings, YellowPointDemotionStatusSettings yellowPointDemotionStatusSettings, LandingFollowTabSettings landingFollowTabSettings, BubbleNoticeSettings bubbleNoticeSettings, FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings, ActiveHighFollowResultSettings activeHighFollowResultSettings) {
        this.statusCode = i;
        this.statusMsg = str;
        this.followNumberDotDisplaySettings = followNumberDotDisplaySettings;
        this.yellowDotDemotionStatusSettings = yellowPointDemotionStatusSettings;
        this.landingFollowTabSettings = landingFollowTabSettings;
        this.bubbleNoticeSettings = bubbleNoticeSettings;
        this.followYellowPointDisplayExtendSettings = followYellowPointDisplayExtendSettings;
        this.activeHighFollowResultSettings = activeHighFollowResultSettings;
    }
}
