package com.ss.android.ugc.aweme.requestcombine.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SettingCombineDataModel {

    @SerializedName("/aweme/v1/abtest/param/")
    public AbTestCombineModel abTestCombineModel;

    @SerializedName("/aweme/v2/activity/settings/")
    public ActivitySettingCombineModel activitySetting;

    @SerializedName("/aweme/v1/settings/")
    public AwemeSettingCombineModel awemeSetting;

    @SerializedName("/aweme/v1/commerce/settings/")
    public CommerceSettingCombineModel commerceSettingCombineModel;

    @SerializedName("/aweme/v1/compliance/settings/")
    public ComplianceSettingCombineModel complianceSetting;

    @SerializedName("/webcast/setting/")
    public LiveSettingCombineModel liveSetting;

    @SerializedName("/aweme/v1/nearby/init/")
    public NearbyFenceCombineModel nearbyCrowdModel;

    @SerializedName("/aweme/v1/notice/count/")
    public NoticeCountCombineModel noticeCountModel;

    @SerializedName("aweme/v1/notice/preload/config/")
    public final NoticePreloadInfoCombineModel noticePreloadInfoCombineModel;

    @SerializedName("/aweme/v1/efficiency_portrait/")
    public final PortraitCombineModel portraitCombineModel;

    @SerializedName("/aweme/v1/rate/settings/")
    public RateSettingCombineModel rateSettingCombineModel;

    @SerializedName("/aweme/v1/poi/samecity/active/")
    public SameCityCombineModel sameCityModel;

    @SerializedName("/aweme/v2/platform/share/settings/")
    public ShareSettingCombineModel shareSettingCombineModel;

    @SerializedName("/aweme/v1/social/count/")
    public final SocialCountCombineModel socialCountModel;

    @SerializedName("/aweme/v1/social/familiar/settings/")
    public final SocialFamiliarSettingsCombineModel socialFamiliarCombineModel;

    @SerializedName("/aweme/v1/social/setting/center/")
    public final SocialSettingCenterCombineModel socialSettingCenterCombineModel;

    @SerializedName("/aweme/v1/social/settings/")
    public final SocialSettingCombineModel socialSettingCombineModel;

    @SerializedName("/service/settings/v3/")
    public UnifiedSettingCombineModel unifiedSettingCombineModel;

    @SerializedName("/aweme/v1/user/settings/")
    public UserSettingCombineModel userSettingCombineModel;

    @SerializedName("/aweme/v1/user/yellow_point/")
    public YellowPointCombineModel yellowPointModel;

    public final SettingCombineDataModel copy(UnifiedSettingCombineModel unifiedSettingCombineModel, AwemeSettingCombineModel awemeSettingCombineModel, UserSettingCombineModel userSettingCombineModel, CommerceSettingCombineModel commerceSettingCombineModel, AbTestCombineModel abTestCombineModel, ShareSettingCombineModel shareSettingCombineModel, RateSettingCombineModel rateSettingCombineModel, SameCityCombineModel sameCityCombineModel, NearbyFenceCombineModel nearbyFenceCombineModel, NoticeCountCombineModel noticeCountCombineModel, SocialCountCombineModel socialCountCombineModel, LiveSettingCombineModel liveSettingCombineModel, ComplianceSettingCombineModel complianceSettingCombineModel, YellowPointCombineModel yellowPointCombineModel, ActivitySettingCombineModel activitySettingCombineModel, SocialSettingCombineModel socialSettingCombineModel, SocialSettingCenterCombineModel socialSettingCenterCombineModel, PortraitCombineModel portraitCombineModel, SocialFamiliarSettingsCombineModel socialFamiliarSettingsCombineModel, NoticePreloadInfoCombineModel noticePreloadInfoCombineModel) {
        return new SettingCombineDataModel(unifiedSettingCombineModel, awemeSettingCombineModel, userSettingCombineModel, commerceSettingCombineModel, abTestCombineModel, shareSettingCombineModel, rateSettingCombineModel, sameCityCombineModel, nearbyFenceCombineModel, noticeCountCombineModel, socialCountCombineModel, liveSettingCombineModel, complianceSettingCombineModel, yellowPointCombineModel, activitySettingCombineModel, socialSettingCombineModel, socialSettingCenterCombineModel, portraitCombineModel, socialFamiliarSettingsCombineModel, noticePreloadInfoCombineModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SettingCombineDataModel)) {
            return false;
        }
        SettingCombineDataModel settingCombineDataModel = (SettingCombineDataModel) obj;
        return Intrinsics.areEqual(this.unifiedSettingCombineModel, settingCombineDataModel.unifiedSettingCombineModel) && Intrinsics.areEqual(this.awemeSetting, settingCombineDataModel.awemeSetting) && Intrinsics.areEqual(this.userSettingCombineModel, settingCombineDataModel.userSettingCombineModel) && Intrinsics.areEqual(this.commerceSettingCombineModel, settingCombineDataModel.commerceSettingCombineModel) && Intrinsics.areEqual(this.abTestCombineModel, settingCombineDataModel.abTestCombineModel) && Intrinsics.areEqual(this.shareSettingCombineModel, settingCombineDataModel.shareSettingCombineModel) && Intrinsics.areEqual(this.rateSettingCombineModel, settingCombineDataModel.rateSettingCombineModel) && Intrinsics.areEqual(this.sameCityModel, settingCombineDataModel.sameCityModel) && Intrinsics.areEqual(this.nearbyCrowdModel, settingCombineDataModel.nearbyCrowdModel) && Intrinsics.areEqual(this.noticeCountModel, settingCombineDataModel.noticeCountModel) && Intrinsics.areEqual(this.socialCountModel, settingCombineDataModel.socialCountModel) && Intrinsics.areEqual(this.liveSetting, settingCombineDataModel.liveSetting) && Intrinsics.areEqual(this.complianceSetting, settingCombineDataModel.complianceSetting) && Intrinsics.areEqual(this.yellowPointModel, settingCombineDataModel.yellowPointModel) && Intrinsics.areEqual(this.activitySetting, settingCombineDataModel.activitySetting) && Intrinsics.areEqual(this.socialSettingCombineModel, settingCombineDataModel.socialSettingCombineModel) && Intrinsics.areEqual(this.socialSettingCenterCombineModel, settingCombineDataModel.socialSettingCenterCombineModel) && Intrinsics.areEqual(this.portraitCombineModel, settingCombineDataModel.portraitCombineModel) && Intrinsics.areEqual(this.socialFamiliarCombineModel, settingCombineDataModel.socialFamiliarCombineModel) && Intrinsics.areEqual(this.noticePreloadInfoCombineModel, settingCombineDataModel.noticePreloadInfoCombineModel);
    }

    public int hashCode() {
        UnifiedSettingCombineModel unifiedSettingCombineModel = this.unifiedSettingCombineModel;
        int iHashCode = (unifiedSettingCombineModel == null ? 0 : unifiedSettingCombineModel.hashCode()) * 31;
        AwemeSettingCombineModel awemeSettingCombineModel = this.awemeSetting;
        int iHashCode2 = (iHashCode + (awemeSettingCombineModel == null ? 0 : awemeSettingCombineModel.hashCode())) * 31;
        UserSettingCombineModel userSettingCombineModel = this.userSettingCombineModel;
        int iHashCode3 = (iHashCode2 + (userSettingCombineModel == null ? 0 : userSettingCombineModel.hashCode())) * 31;
        CommerceSettingCombineModel commerceSettingCombineModel = this.commerceSettingCombineModel;
        int iHashCode4 = (iHashCode3 + (commerceSettingCombineModel == null ? 0 : commerceSettingCombineModel.hashCode())) * 31;
        AbTestCombineModel abTestCombineModel = this.abTestCombineModel;
        int iHashCode5 = (iHashCode4 + (abTestCombineModel == null ? 0 : abTestCombineModel.hashCode())) * 31;
        ShareSettingCombineModel shareSettingCombineModel = this.shareSettingCombineModel;
        int iHashCode6 = (iHashCode5 + (shareSettingCombineModel == null ? 0 : shareSettingCombineModel.hashCode())) * 31;
        RateSettingCombineModel rateSettingCombineModel = this.rateSettingCombineModel;
        int iHashCode7 = (iHashCode6 + (rateSettingCombineModel == null ? 0 : rateSettingCombineModel.hashCode())) * 31;
        SameCityCombineModel sameCityCombineModel = this.sameCityModel;
        int iHashCode8 = (iHashCode7 + (sameCityCombineModel == null ? 0 : sameCityCombineModel.hashCode())) * 31;
        NearbyFenceCombineModel nearbyFenceCombineModel = this.nearbyCrowdModel;
        int iHashCode9 = (iHashCode8 + (nearbyFenceCombineModel == null ? 0 : nearbyFenceCombineModel.hashCode())) * 31;
        NoticeCountCombineModel noticeCountCombineModel = this.noticeCountModel;
        int iHashCode10 = (iHashCode9 + (noticeCountCombineModel == null ? 0 : noticeCountCombineModel.hashCode())) * 31;
        SocialCountCombineModel socialCountCombineModel = this.socialCountModel;
        int iHashCode11 = (iHashCode10 + (socialCountCombineModel == null ? 0 : socialCountCombineModel.hashCode())) * 31;
        LiveSettingCombineModel liveSettingCombineModel = this.liveSetting;
        int iHashCode12 = (iHashCode11 + (liveSettingCombineModel == null ? 0 : liveSettingCombineModel.hashCode())) * 31;
        ComplianceSettingCombineModel complianceSettingCombineModel = this.complianceSetting;
        int iHashCode13 = (iHashCode12 + (complianceSettingCombineModel == null ? 0 : complianceSettingCombineModel.hashCode())) * 31;
        YellowPointCombineModel yellowPointCombineModel = this.yellowPointModel;
        int iHashCode14 = (iHashCode13 + (yellowPointCombineModel == null ? 0 : yellowPointCombineModel.hashCode())) * 31;
        ActivitySettingCombineModel activitySettingCombineModel = this.activitySetting;
        int iHashCode15 = (iHashCode14 + (activitySettingCombineModel == null ? 0 : activitySettingCombineModel.hashCode())) * 31;
        SocialSettingCombineModel socialSettingCombineModel = this.socialSettingCombineModel;
        int iHashCode16 = (iHashCode15 + (socialSettingCombineModel == null ? 0 : socialSettingCombineModel.hashCode())) * 31;
        SocialSettingCenterCombineModel socialSettingCenterCombineModel = this.socialSettingCenterCombineModel;
        int iHashCode17 = (iHashCode16 + (socialSettingCenterCombineModel == null ? 0 : socialSettingCenterCombineModel.hashCode())) * 31;
        PortraitCombineModel portraitCombineModel = this.portraitCombineModel;
        int iHashCode18 = (iHashCode17 + (portraitCombineModel == null ? 0 : portraitCombineModel.hashCode())) * 31;
        SocialFamiliarSettingsCombineModel socialFamiliarSettingsCombineModel = this.socialFamiliarCombineModel;
        int iHashCode19 = (iHashCode18 + (socialFamiliarSettingsCombineModel == null ? 0 : socialFamiliarSettingsCombineModel.hashCode())) * 31;
        NoticePreloadInfoCombineModel noticePreloadInfoCombineModel = this.noticePreloadInfoCombineModel;
        return iHashCode19 + (noticePreloadInfoCombineModel != null ? noticePreloadInfoCombineModel.hashCode() : 0);
    }

    public String toString() {
        return "SettingCombineDataModel(unifiedSettingCombineModel=" + this.unifiedSettingCombineModel + ", awemeSetting=" + this.awemeSetting + ", userSettingCombineModel=" + this.userSettingCombineModel + ", commerceSettingCombineModel=" + this.commerceSettingCombineModel + ", abTestCombineModel=" + this.abTestCombineModel + ", shareSettingCombineModel=" + this.shareSettingCombineModel + ", rateSettingCombineModel=" + this.rateSettingCombineModel + ", sameCityModel=" + this.sameCityModel + ", nearbyCrowdModel=" + this.nearbyCrowdModel + ", noticeCountModel=" + this.noticeCountModel + ", socialCountModel=" + this.socialCountModel + ", liveSetting=" + this.liveSetting + ", complianceSetting=" + this.complianceSetting + ", yellowPointModel=" + this.yellowPointModel + ", activitySetting=" + this.activitySetting + ", socialSettingCombineModel=" + this.socialSettingCombineModel + ", socialSettingCenterCombineModel=" + this.socialSettingCenterCombineModel + ", portraitCombineModel=" + this.portraitCombineModel + ", socialFamiliarCombineModel=" + this.socialFamiliarCombineModel + ", noticePreloadInfoCombineModel=" + this.noticePreloadInfoCombineModel + ')';
    }

    public final AbTestCombineModel getAbTestCombineModel() {
        return this.abTestCombineModel;
    }

    public final ActivitySettingCombineModel getActivitySetting() {
        return this.activitySetting;
    }

    public final AwemeSettingCombineModel getAwemeSetting() {
        return this.awemeSetting;
    }

    public final CommerceSettingCombineModel getCommerceSettingCombineModel() {
        return this.commerceSettingCombineModel;
    }

    public final ComplianceSettingCombineModel getComplianceSetting() {
        return this.complianceSetting;
    }

    public final LiveSettingCombineModel getLiveSetting() {
        return this.liveSetting;
    }

    public final NearbyFenceCombineModel getNearbyCrowdModel() {
        return this.nearbyCrowdModel;
    }

    public final NoticeCountCombineModel getNoticeCountModel() {
        return this.noticeCountModel;
    }

    public final NoticePreloadInfoCombineModel getNoticePreloadInfoCombineModel() {
        return this.noticePreloadInfoCombineModel;
    }

    public final PortraitCombineModel getPortraitCombineModel() {
        return this.portraitCombineModel;
    }

    public final RateSettingCombineModel getRateSettingCombineModel() {
        return this.rateSettingCombineModel;
    }

    public final SameCityCombineModel getSameCityModel() {
        return this.sameCityModel;
    }

    public final ShareSettingCombineModel getShareSettingCombineModel() {
        return this.shareSettingCombineModel;
    }

    public final SocialCountCombineModel getSocialCountModel() {
        return this.socialCountModel;
    }

    public final SocialFamiliarSettingsCombineModel getSocialFamiliarCombineModel() {
        return this.socialFamiliarCombineModel;
    }

    public final SocialSettingCenterCombineModel getSocialSettingCenterCombineModel() {
        return this.socialSettingCenterCombineModel;
    }

    public final SocialSettingCombineModel getSocialSettingCombineModel() {
        return this.socialSettingCombineModel;
    }

    public final UnifiedSettingCombineModel getUnifiedSettingCombineModel() {
        return this.unifiedSettingCombineModel;
    }

    public final UserSettingCombineModel getUserSettingCombineModel() {
        return this.userSettingCombineModel;
    }

    public final YellowPointCombineModel getYellowPointModel() {
        return this.yellowPointModel;
    }

    public SettingCombineDataModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAbTestCombineModel(AbTestCombineModel abTestCombineModel) {
        this.abTestCombineModel = abTestCombineModel;
    }

    public final void setActivitySetting(ActivitySettingCombineModel activitySettingCombineModel) {
        this.activitySetting = activitySettingCombineModel;
    }

    public final void setAwemeSetting(AwemeSettingCombineModel awemeSettingCombineModel) {
        this.awemeSetting = awemeSettingCombineModel;
    }

    public final void setCommerceSettingCombineModel(CommerceSettingCombineModel commerceSettingCombineModel) {
        this.commerceSettingCombineModel = commerceSettingCombineModel;
    }

    public final void setComplianceSetting(ComplianceSettingCombineModel complianceSettingCombineModel) {
        this.complianceSetting = complianceSettingCombineModel;
    }

    public final void setLiveSetting(LiveSettingCombineModel liveSettingCombineModel) {
        this.liveSetting = liveSettingCombineModel;
    }

    public final void setNearbyCrowdModel(NearbyFenceCombineModel nearbyFenceCombineModel) {
        this.nearbyCrowdModel = nearbyFenceCombineModel;
    }

    public final void setNoticeCountModel(NoticeCountCombineModel noticeCountCombineModel) {
        this.noticeCountModel = noticeCountCombineModel;
    }

    public final void setRateSettingCombineModel(RateSettingCombineModel rateSettingCombineModel) {
        this.rateSettingCombineModel = rateSettingCombineModel;
    }

    public final void setSameCityModel(SameCityCombineModel sameCityCombineModel) {
        this.sameCityModel = sameCityCombineModel;
    }

    public final void setShareSettingCombineModel(ShareSettingCombineModel shareSettingCombineModel) {
        this.shareSettingCombineModel = shareSettingCombineModel;
    }

    public final void setUnifiedSettingCombineModel(UnifiedSettingCombineModel unifiedSettingCombineModel) {
        this.unifiedSettingCombineModel = unifiedSettingCombineModel;
    }

    public final void setUserSettingCombineModel(UserSettingCombineModel userSettingCombineModel) {
        this.userSettingCombineModel = userSettingCombineModel;
    }

    public final void setYellowPointModel(YellowPointCombineModel yellowPointCombineModel) {
        this.yellowPointModel = yellowPointCombineModel;
    }

    public SettingCombineDataModel(UnifiedSettingCombineModel unifiedSettingCombineModel, AwemeSettingCombineModel awemeSettingCombineModel, UserSettingCombineModel userSettingCombineModel, CommerceSettingCombineModel commerceSettingCombineModel, AbTestCombineModel abTestCombineModel, ShareSettingCombineModel shareSettingCombineModel, RateSettingCombineModel rateSettingCombineModel, SameCityCombineModel sameCityCombineModel, NearbyFenceCombineModel nearbyFenceCombineModel, NoticeCountCombineModel noticeCountCombineModel, SocialCountCombineModel socialCountCombineModel, LiveSettingCombineModel liveSettingCombineModel, ComplianceSettingCombineModel complianceSettingCombineModel, YellowPointCombineModel yellowPointCombineModel, ActivitySettingCombineModel activitySettingCombineModel, SocialSettingCombineModel socialSettingCombineModel, SocialSettingCenterCombineModel socialSettingCenterCombineModel, PortraitCombineModel portraitCombineModel, SocialFamiliarSettingsCombineModel socialFamiliarSettingsCombineModel, NoticePreloadInfoCombineModel noticePreloadInfoCombineModel) {
        this.unifiedSettingCombineModel = unifiedSettingCombineModel;
        this.awemeSetting = awemeSettingCombineModel;
        this.userSettingCombineModel = userSettingCombineModel;
        this.commerceSettingCombineModel = commerceSettingCombineModel;
        this.abTestCombineModel = abTestCombineModel;
        this.shareSettingCombineModel = shareSettingCombineModel;
        this.rateSettingCombineModel = rateSettingCombineModel;
        this.sameCityModel = sameCityCombineModel;
        this.nearbyCrowdModel = nearbyFenceCombineModel;
        this.noticeCountModel = noticeCountCombineModel;
        this.socialCountModel = socialCountCombineModel;
        this.liveSetting = liveSettingCombineModel;
        this.complianceSetting = complianceSettingCombineModel;
        this.yellowPointModel = yellowPointCombineModel;
        this.activitySetting = activitySettingCombineModel;
        this.socialSettingCombineModel = socialSettingCombineModel;
        this.socialSettingCenterCombineModel = socialSettingCenterCombineModel;
        this.portraitCombineModel = portraitCombineModel;
        this.socialFamiliarCombineModel = socialFamiliarSettingsCombineModel;
        this.noticePreloadInfoCombineModel = noticePreloadInfoCombineModel;
    }
}
