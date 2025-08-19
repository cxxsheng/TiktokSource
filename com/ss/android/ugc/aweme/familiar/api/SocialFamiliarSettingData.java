package com.ss.android.ugc.aweme.familiar.api;

import X.C634002Sp;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SocialFamiliarSettingData {

    @SerializedName("activity_settings")
    public C634002Sp activitySettings;

    @SerializedName("cf_biz_account_demotion_time")
    public final Long cfBizAccountDemotionTime;

    @SerializedName("is_cf_story_new_style")
    public final Boolean isCfStoryNewStyle;

    @SerializedName("is_complete_cf_obd")
    public final Boolean isCompleteCfObd;

    @SerializedName("is_complete_mate_obd")
    public final Integer isCompleteMateObd;

    @SerializedName("is_moment_story_assets_migrated")
    public final Boolean isMomentStoryAssetsMigrated;

    @SerializedName("is_moment_tab_migrated")
    public final Boolean isMomentTabMigrated;

    @SerializedName("is_show_cf_comment_obd")
    public final Boolean isShowCfCommentObd;

    @SerializedName("is_show_mate_obd")
    public final Boolean isShowMateObd;

    @SerializedName("is_show_mate_publish_obd")
    public final Boolean isShowMatePublishObd;

    @SerializedName("is_show_pop_obd")
    public final Boolean isShowPopObd;

    @SerializedName("is_show_pop_recommend_obd")
    public final Boolean isShowPopRecommendObd;

    @SerializedName("is_show_story_obd")
    public final Boolean isShowStoryObd;

    @SerializedName("is_story_visit_list_bubble_shown")
    public final Boolean isStoryVisitListBubbleShown;

    @SerializedName("moment_migration_type")
    public final Integer momentMigrationType;

    @SerializedName("moment_story_merge")
    public final Integer momentStoryMerge;

    @SerializedName("need_tips")
    public final Boolean needTips;

    @SerializedName("boarding_timestamp")
    public final Long sk2Onboard;

    @SerializedName("social_brand_mapping")
    public final Map<String, String> socialBrandMapping;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    public final SocialFamiliarSettingData copy(int i, C634002Sp c634002Sp, Boolean bool, String str, Long l, Integer num, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Long l2, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Integer num2, Boolean bool11, Boolean bool12, Integer num3, Map<String, String> map) {
        return new SocialFamiliarSettingData(i, c634002Sp, bool, str, l, num, bool2, bool3, bool4, bool5, bool6, l2, bool7, bool8, bool9, bool10, num2, bool11, bool12, num3, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SocialFamiliarSettingData)) {
            return false;
        }
        SocialFamiliarSettingData socialFamiliarSettingData = (SocialFamiliarSettingData) obj;
        return this.statusCode == socialFamiliarSettingData.statusCode && Intrinsics.areEqual(this.activitySettings, socialFamiliarSettingData.activitySettings) && Intrinsics.areEqual(this.needTips, socialFamiliarSettingData.needTips) && Intrinsics.areEqual(this.statusMsg, socialFamiliarSettingData.statusMsg) && Intrinsics.areEqual(this.sk2Onboard, socialFamiliarSettingData.sk2Onboard) && Intrinsics.areEqual(this.isCompleteMateObd, socialFamiliarSettingData.isCompleteMateObd) && Intrinsics.areEqual(this.isShowStoryObd, socialFamiliarSettingData.isShowStoryObd) && Intrinsics.areEqual(this.isShowPopObd, socialFamiliarSettingData.isShowPopObd) && Intrinsics.areEqual(this.isShowMateObd, socialFamiliarSettingData.isShowMateObd) && Intrinsics.areEqual(this.isShowMatePublishObd, socialFamiliarSettingData.isShowMatePublishObd) && Intrinsics.areEqual(this.isShowPopRecommendObd, socialFamiliarSettingData.isShowPopRecommendObd) && Intrinsics.areEqual(this.cfBizAccountDemotionTime, socialFamiliarSettingData.cfBizAccountDemotionTime) && Intrinsics.areEqual(this.isShowCfCommentObd, socialFamiliarSettingData.isShowCfCommentObd) && Intrinsics.areEqual(this.isCfStoryNewStyle, socialFamiliarSettingData.isCfStoryNewStyle) && Intrinsics.areEqual(this.isCompleteCfObd, socialFamiliarSettingData.isCompleteCfObd) && Intrinsics.areEqual(this.isMomentTabMigrated, socialFamiliarSettingData.isMomentTabMigrated) && Intrinsics.areEqual(this.momentMigrationType, socialFamiliarSettingData.momentMigrationType) && Intrinsics.areEqual(this.isMomentStoryAssetsMigrated, socialFamiliarSettingData.isMomentStoryAssetsMigrated) && Intrinsics.areEqual(this.isStoryVisitListBubbleShown, socialFamiliarSettingData.isStoryVisitListBubbleShown) && Intrinsics.areEqual(this.momentStoryMerge, socialFamiliarSettingData.momentStoryMerge) && Intrinsics.areEqual(this.socialBrandMapping, socialFamiliarSettingData.socialBrandMapping);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        C634002Sp c634002Sp = this.activitySettings;
        int iHashCode = (i + (c634002Sp == null ? 0 : c634002Sp.hashCode())) * 31;
        Boolean bool = this.needTips;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.statusMsg;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.sk2Onboard;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.isCompleteMateObd;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool2 = this.isShowStoryObd;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isShowPopObd;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isShowMateObd;
        int iHashCode8 = (iHashCode7 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.isShowMatePublishObd;
        int iHashCode9 = (iHashCode8 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.isShowPopRecommendObd;
        int iHashCode10 = (iHashCode9 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Long l2 = this.cfBizAccountDemotionTime;
        int iHashCode11 = (iHashCode10 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool7 = this.isShowCfCommentObd;
        int iHashCode12 = (iHashCode11 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.isCfStoryNewStyle;
        int iHashCode13 = (iHashCode12 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Boolean bool9 = this.isCompleteCfObd;
        int iHashCode14 = (iHashCode13 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        Boolean bool10 = this.isMomentTabMigrated;
        int iHashCode15 = (iHashCode14 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
        Integer num2 = this.momentMigrationType;
        int iHashCode16 = (iHashCode15 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool11 = this.isMomentStoryAssetsMigrated;
        int iHashCode17 = (iHashCode16 + (bool11 == null ? 0 : bool11.hashCode())) * 31;
        Boolean bool12 = this.isStoryVisitListBubbleShown;
        int iHashCode18 = (iHashCode17 + (bool12 == null ? 0 : bool12.hashCode())) * 31;
        Integer num3 = this.momentStoryMerge;
        int iHashCode19 = (iHashCode18 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Map<String, String> map = this.socialBrandMapping;
        return iHashCode19 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "SocialFamiliarSettingData(statusCode=" + this.statusCode + ", activitySettings=" + this.activitySettings + ", needTips=" + this.needTips + ", statusMsg=" + this.statusMsg + ", sk2Onboard=" + this.sk2Onboard + ", isCompleteMateObd=" + this.isCompleteMateObd + ", isShowStoryObd=" + this.isShowStoryObd + ", isShowPopObd=" + this.isShowPopObd + ", isShowMateObd=" + this.isShowMateObd + ", isShowMatePublishObd=" + this.isShowMatePublishObd + ", isShowPopRecommendObd=" + this.isShowPopRecommendObd + ", cfBizAccountDemotionTime=" + this.cfBizAccountDemotionTime + ", isShowCfCommentObd=" + this.isShowCfCommentObd + ", isCfStoryNewStyle=" + this.isCfStoryNewStyle + ", isCompleteCfObd=" + this.isCompleteCfObd + ", isMomentTabMigrated=" + this.isMomentTabMigrated + ", momentMigrationType=" + this.momentMigrationType + ", isMomentStoryAssetsMigrated=" + this.isMomentStoryAssetsMigrated + ", isStoryVisitListBubbleShown=" + this.isStoryVisitListBubbleShown + ", momentStoryMerge=" + this.momentStoryMerge + ", socialBrandMapping=" + this.socialBrandMapping + ')';
    }

    public final C634002Sp getActivitySettings() {
        return this.activitySettings;
    }

    public final Long getCfBizAccountDemotionTime() {
        return this.cfBizAccountDemotionTime;
    }

    public final Integer getMomentMigrationType() {
        return this.momentMigrationType;
    }

    public final Integer getMomentStoryMerge() {
        return this.momentStoryMerge;
    }

    public final Boolean getNeedTips() {
        return this.needTips;
    }

    public final Long getSk2Onboard() {
        return this.sk2Onboard;
    }

    public final Map<String, String> getSocialBrandMapping() {
        return this.socialBrandMapping;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final Boolean isCfStoryNewStyle() {
        return this.isCfStoryNewStyle;
    }

    public final Boolean isCompleteCfObd() {
        return this.isCompleteCfObd;
    }

    public final Integer isCompleteMateObd() {
        return this.isCompleteMateObd;
    }

    public final Boolean isMomentStoryAssetsMigrated() {
        return this.isMomentStoryAssetsMigrated;
    }

    public final Boolean isMomentTabMigrated() {
        return this.isMomentTabMigrated;
    }

    public final Boolean isShowCfCommentObd() {
        return this.isShowCfCommentObd;
    }

    public final Boolean isShowMateObd() {
        return this.isShowMateObd;
    }

    public final Boolean isShowMatePublishObd() {
        return this.isShowMatePublishObd;
    }

    public final Boolean isShowPopObd() {
        return this.isShowPopObd;
    }

    public final Boolean isShowPopRecommendObd() {
        return this.isShowPopRecommendObd;
    }

    public final Boolean isShowStoryObd() {
        return this.isShowStoryObd;
    }

    public final Boolean isStoryVisitListBubbleShown() {
        return this.isStoryVisitListBubbleShown;
    }

    public SocialFamiliarSettingData() {
        this(-1, null, Boolean.FALSE, null, null, 3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setActivitySettings(C634002Sp c634002Sp) {
        this.activitySettings = c634002Sp;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public SocialFamiliarSettingData(int i, C634002Sp c634002Sp, Boolean bool, String str, Long l, Integer num, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Long l2, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Integer num2, Boolean bool11, Boolean bool12, Integer num3, Map<String, String> map) {
        this.statusCode = i;
        this.activitySettings = c634002Sp;
        this.needTips = bool;
        this.statusMsg = str;
        this.sk2Onboard = l;
        this.isCompleteMateObd = num;
        this.isShowStoryObd = bool2;
        this.isShowPopObd = bool3;
        this.isShowMateObd = bool4;
        this.isShowMatePublishObd = bool5;
        this.isShowPopRecommendObd = bool6;
        this.cfBizAccountDemotionTime = l2;
        this.isShowCfCommentObd = bool7;
        this.isCfStoryNewStyle = bool8;
        this.isCompleteCfObd = bool9;
        this.isMomentTabMigrated = bool10;
        this.momentMigrationType = num2;
        this.isMomentStoryAssetsMigrated = bool11;
        this.isStoryVisitListBubbleShown = bool12;
        this.momentStoryMerge = num3;
        this.socialBrandMapping = map;
    }
}
