package com.ss.android.ugc.aweme.homepage.api.data;

import X.C1005210c9k;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyGeneralBubbleStruct implements Parcelable {
    public static final Parcelable.Creator<NearbyGeneralBubbleStruct> CREATOR = new C445510HSg(NearbyGeneralBubbleStruct.class);
    public static final C1005210c9k Companion = new Object() { // from class: X.0c9k
    };

    @SerializedName("atomic_task")
    public String atomicTask;

    @SerializedName("attribute")
    public int attribute;

    @SerializedName("avoid_other_bubble_type")
    public Map<Integer, Integer> avoidOtherBubbleType;

    @SerializedName("avoid_other_bubble_type_second")
    public Map<Integer, Integer> avoidOtherBubbleTypeSec;
    public transient int blockStage;

    @SerializedName("bubble_action")
    public Integer bubbleAction;

    @SerializedName("bubble_icon_url")
    public UrlStruct bubbleIconUrl;

    @SerializedName("bubble_id")
    public String bubbleId;

    @SerializedName("bubble_img_type")
    public Integer bubbleImgType;

    @SerializedName("bubble_img_url")
    public UrlStruct bubbleImgUrl;

    @SerializedName("bubble_show_duration")
    public Integer bubbleShowDuration;

    @SerializedName("bubble_show_out_click")
    public int bubbleShowOutClick;
    public long bubbleShowTime;

    @SerializedName("bubble_text")
    public String bubbleText;

    @SerializedName("bubble_type_category")
    public String bubbleTypeCategory;
    public transient String canShowInAid;

    @SerializedName("clear_force_city")
    public int clearForceCity;

    @SerializedName("common_avoid_disable")
    public List<Integer> commonAvoidDisable;

    @SerializedName("common_trans_info")
    public String commonTransInfo;

    @SerializedName("diamond_trans_info")
    public String diamondTransInfo;

    @SerializedName("diamond_update_info")
    public String diamondUpdateInfo;

    @SerializedName("dot_downgrade_time")
    public long dotDowngradeTime;

    @SerializedName("dot_priority")
    public int dotPriority;

    @SerializedName("dot_style")
    public Integer dotStyle;

    @SerializedName("dot_text")
    public String dotText;

    @SerializedName("enter_bubble")
    public String enterBubble;

    @SerializedName("expose_msg")
    public String exposeMsg;

    @SerializedName("expose_upload_type")
    public int exposeUploadType;

    @SerializedName("extra_diamond_track_param")
    public String extraDiamondTrackParam;

    @SerializedName("extra_feed_track_param")
    public String extraFeedTrackParam;

    @SerializedName("feed_gid_info")
    public String feedGidInfo;

    @SerializedName("feed_style_config")
    public NearbyFeedStyleConfig feedStyleConfig;

    @SerializedName("first_pull_scene")
    public Integer firstPullScene;

    @SerializedName("float_back_info")
    public String floatBackInfo;

    @SerializedName("force_city")
    public String forceCity;

    @SerializedName("freq_key_array")
    public List<NearbyGeneralBubbleFrequencyBean> freqKeyArray;
    public transient boolean fromMsgReach;

    @SerializedName("groupon_bubble_component_id")
    public String grouponBubbleComponentId;

    @SerializedName("groupon_dot_component_id")
    public String grouponDotComponentId;

    @SerializedName("groupon_search_params")
    public String grouponSearchParam;

    @SerializedName("guide_context")
    public String guideContext;

    @SerializedName("guide_context_trigger")
    public Integer guideContextTrigger;

    @SerializedName("guide_double_check_config")
    public GuideDoubleCheckConfig guideDoubleCheckConfig;

    @SerializedName("impression_svr_data")
    public String impressionSvrData;
    public boolean isCachedInMemory;
    public transient boolean isDotAfterBubbleDismiss;
    public transient boolean isDotAfterDowngrade;
    public boolean isRebootDot;

    @SerializedName("limit_did")
    public String limitDid;

    @SerializedName("limit_uid")
    public String limitUid;
    public long messageGetTime;

    @SerializedName("migrate_extra")
    public String migrateExtra;

    @SerializedName("nearby_bubble_component_id")
    public String nearbyBubbleComponentId;

    @SerializedName("nearby_dot_component_id")
    public String nearbyDotComponentId;

    @SerializedName("open_sub_page")
    public String nearbySubPage;

    @SerializedName("not_dot_undertake")
    public int notDotUndertake;

    @SerializedName("notice_category")
    public String noticeCategory;

    @SerializedName("on_show_action")
    public BubbleDotOnShowAction onShowAction;

    @SerializedName("page_type")
    public int pageType;

    @SerializedName("pre_tip_text")
    public String preTipText;

    @SerializedName("priority")
    public Integer priority;
    public transient String reason;

    @SerializedName("reboot_recover_dot")
    public int rebootRecoverDot;

    @SerializedName("reboot_recover_dot_config")
    public NearbyRebootRecoverDotConfig rebootRecoverDotConfig;

    @SerializedName("red_dot_remove_time")
    public Long redDotRemoveTime;

    @SerializedName("red_dot_remove_timestamp")
    public Long redDotRemoveTimestamp;

    @SerializedName("remove_dot_user_change")
    public int removeDotUserChange;

    @SerializedName("resource_trans_info")
    public String resourceTransInfo;

    @SerializedName(Scene.SCENE_SERVICE)
    public Integer scene;

    @SerializedName("scene_type")
    public Integer sceneType;

    @SerializedName("search_trans_info")
    public String searchTransInfo;
    public transient String source;

    @SerializedName("style")
    public Integer style;

    @SerializedName("substitute_page_type")
    public int substitutePageType;

    @SerializedName("throttle_time")
    public Integer throttleTime;

    @SerializedName("type")
    public Integer type;

    @SerializedName("upload_impression_scene")
    public int uploadImpressionScene;

    @SerializedName("valid_time")
    public Long validTime;

    public final NearbyGeneralBubbleStruct copy(String str, Integer num, Integer num2, String str2, Integer num3, Integer num4, String str3, String str4, String str5, Integer num5, List<NearbyGeneralBubbleFrequencyBean> list, Integer num6, List<Integer> list2, Map<Integer, Integer> map, Map<Integer, Integer> map2, String str6, String str7, Integer num7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Integer num8, Long l, Long l2, Long l3, UrlStruct urlStruct, Integer num9, UrlStruct urlStruct2, Integer num10, String str15, String str16, int i, int i2, Integer num11, int i3, int i4, int i5, int i6, String str17, Integer num12, String str18, String str19, String str20, String str21, int i7, NearbyFeedStyleConfig nearbyFeedStyleConfig, NearbyRebootRecoverDotConfig rebootRecoverDotConfig, GuideDoubleCheckConfig guideDoubleCheckConfig, long j, String str22, int i8, String str23, int i9, String str24, int i10, String str25, String str26, BubbleDotOnShowAction bubbleDotOnShowAction, int i11, String str27, String str28, String str29, String str30) {
        Intrinsics.checkNotNullParameter(rebootRecoverDotConfig, "rebootRecoverDotConfig");
        return new NearbyGeneralBubbleStruct(str, num, num2, str2, num3, num4, str3, str4, str5, num5, list, num6, list2, map, map2, str6, str7, num7, str8, str9, str10, str11, str12, str13, str14, num8, l, l2, l3, urlStruct, num9, urlStruct2, num10, str15, str16, i, i2, num11, i3, i4, i5, i6, str17, num12, str18, str19, str20, str21, i7, nearbyFeedStyleConfig, rebootRecoverDotConfig, guideDoubleCheckConfig, j, str22, i8, str23, i9, str24, i10, str25, str26, bubbleDotOnShowAction, i11, str27, str28, str29, str30);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyGeneralBubbleStruct)) {
            return false;
        }
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = (NearbyGeneralBubbleStruct) obj;
        return Intrinsics.areEqual(this.bubbleId, nearbyGeneralBubbleStruct.bubbleId) && Intrinsics.areEqual(this.bubbleAction, nearbyGeneralBubbleStruct.bubbleAction) && Intrinsics.areEqual(this.type, nearbyGeneralBubbleStruct.type) && Intrinsics.areEqual(this.bubbleText, nearbyGeneralBubbleStruct.bubbleText) && Intrinsics.areEqual(this.style, nearbyGeneralBubbleStruct.style) && Intrinsics.areEqual(this.scene, nearbyGeneralBubbleStruct.scene) && Intrinsics.areEqual(this.nearbyBubbleComponentId, nearbyGeneralBubbleStruct.nearbyBubbleComponentId) && Intrinsics.areEqual(this.grouponBubbleComponentId, nearbyGeneralBubbleStruct.grouponBubbleComponentId) && Intrinsics.areEqual(this.dotText, nearbyGeneralBubbleStruct.dotText) && Intrinsics.areEqual(this.sceneType, nearbyGeneralBubbleStruct.sceneType) && Intrinsics.areEqual(this.freqKeyArray, nearbyGeneralBubbleStruct.freqKeyArray) && Intrinsics.areEqual(this.throttleTime, nearbyGeneralBubbleStruct.throttleTime) && Intrinsics.areEqual(this.commonAvoidDisable, nearbyGeneralBubbleStruct.commonAvoidDisable) && Intrinsics.areEqual(this.avoidOtherBubbleType, nearbyGeneralBubbleStruct.avoidOtherBubbleType) && Intrinsics.areEqual(this.avoidOtherBubbleTypeSec, nearbyGeneralBubbleStruct.avoidOtherBubbleTypeSec) && Intrinsics.areEqual(this.feedGidInfo, nearbyGeneralBubbleStruct.feedGidInfo) && Intrinsics.areEqual(this.diamondTransInfo, nearbyGeneralBubbleStruct.diamondTransInfo) && Intrinsics.areEqual(this.firstPullScene, nearbyGeneralBubbleStruct.firstPullScene) && Intrinsics.areEqual(this.commonTransInfo, nearbyGeneralBubbleStruct.commonTransInfo) && Intrinsics.areEqual(this.bubbleTypeCategory, nearbyGeneralBubbleStruct.bubbleTypeCategory) && Intrinsics.areEqual(this.noticeCategory, nearbyGeneralBubbleStruct.noticeCategory) && Intrinsics.areEqual(this.extraDiamondTrackParam, nearbyGeneralBubbleStruct.extraDiamondTrackParam) && Intrinsics.areEqual(this.extraFeedTrackParam, nearbyGeneralBubbleStruct.extraFeedTrackParam) && Intrinsics.areEqual(this.exposeMsg, nearbyGeneralBubbleStruct.exposeMsg) && Intrinsics.areEqual(this.impressionSvrData, nearbyGeneralBubbleStruct.impressionSvrData) && Intrinsics.areEqual(this.priority, nearbyGeneralBubbleStruct.priority) && Intrinsics.areEqual(this.validTime, nearbyGeneralBubbleStruct.validTime) && Intrinsics.areEqual(this.redDotRemoveTimestamp, nearbyGeneralBubbleStruct.redDotRemoveTimestamp) && Intrinsics.areEqual(this.redDotRemoveTime, nearbyGeneralBubbleStruct.redDotRemoveTime) && Intrinsics.areEqual(this.bubbleImgUrl, nearbyGeneralBubbleStruct.bubbleImgUrl) && Intrinsics.areEqual(this.bubbleImgType, nearbyGeneralBubbleStruct.bubbleImgType) && Intrinsics.areEqual(this.bubbleIconUrl, nearbyGeneralBubbleStruct.bubbleIconUrl) && Intrinsics.areEqual(this.bubbleShowDuration, nearbyGeneralBubbleStruct.bubbleShowDuration) && Intrinsics.areEqual(this.limitUid, nearbyGeneralBubbleStruct.limitUid) && Intrinsics.areEqual(this.limitDid, nearbyGeneralBubbleStruct.limitDid) && this.bubbleShowOutClick == nearbyGeneralBubbleStruct.bubbleShowOutClick && this.rebootRecoverDot == nearbyGeneralBubbleStruct.rebootRecoverDot && Intrinsics.areEqual(this.dotStyle, nearbyGeneralBubbleStruct.dotStyle) && this.removeDotUserChange == nearbyGeneralBubbleStruct.removeDotUserChange && this.notDotUndertake == nearbyGeneralBubbleStruct.notDotUndertake && this.attribute == nearbyGeneralBubbleStruct.attribute && this.dotPriority == nearbyGeneralBubbleStruct.dotPriority && Intrinsics.areEqual(this.guideContext, nearbyGeneralBubbleStruct.guideContext) && Intrinsics.areEqual(this.guideContextTrigger, nearbyGeneralBubbleStruct.guideContextTrigger) && Intrinsics.areEqual(this.floatBackInfo, nearbyGeneralBubbleStruct.floatBackInfo) && Intrinsics.areEqual(this.diamondUpdateInfo, nearbyGeneralBubbleStruct.diamondUpdateInfo) && Intrinsics.areEqual(this.forceCity, nearbyGeneralBubbleStruct.forceCity) && Intrinsics.areEqual(this.preTipText, nearbyGeneralBubbleStruct.preTipText) && this.clearForceCity == nearbyGeneralBubbleStruct.clearForceCity && Intrinsics.areEqual(this.feedStyleConfig, nearbyGeneralBubbleStruct.feedStyleConfig) && Intrinsics.areEqual(this.rebootRecoverDotConfig, nearbyGeneralBubbleStruct.rebootRecoverDotConfig) && Intrinsics.areEqual(this.guideDoubleCheckConfig, nearbyGeneralBubbleStruct.guideDoubleCheckConfig) && this.dotDowngradeTime == nearbyGeneralBubbleStruct.dotDowngradeTime && Intrinsics.areEqual(this.searchTransInfo, nearbyGeneralBubbleStruct.searchTransInfo) && this.exposeUploadType == nearbyGeneralBubbleStruct.exposeUploadType && Intrinsics.areEqual(this.nearbySubPage, nearbyGeneralBubbleStruct.nearbySubPage) && this.pageType == nearbyGeneralBubbleStruct.pageType && Intrinsics.areEqual(this.grouponSearchParam, nearbyGeneralBubbleStruct.grouponSearchParam) && this.substitutePageType == nearbyGeneralBubbleStruct.substitutePageType && Intrinsics.areEqual(this.nearbyDotComponentId, nearbyGeneralBubbleStruct.nearbyDotComponentId) && Intrinsics.areEqual(this.grouponDotComponentId, nearbyGeneralBubbleStruct.grouponDotComponentId) && Intrinsics.areEqual(this.onShowAction, nearbyGeneralBubbleStruct.onShowAction) && this.uploadImpressionScene == nearbyGeneralBubbleStruct.uploadImpressionScene && Intrinsics.areEqual(this.enterBubble, nearbyGeneralBubbleStruct.enterBubble) && Intrinsics.areEqual(this.resourceTransInfo, nearbyGeneralBubbleStruct.resourceTransInfo) && Intrinsics.areEqual(this.atomicTask, nearbyGeneralBubbleStruct.atomicTask) && Intrinsics.areEqual(this.migrateExtra, nearbyGeneralBubbleStruct.migrateExtra);
    }

    public int hashCode() {
        String str = this.bubbleId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.bubbleAction;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.type;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.bubbleText;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.style;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.scene;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str3 = this.nearbyBubbleComponentId;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.grouponBubbleComponentId;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dotText;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num5 = this.sceneType;
        int iHashCode10 = (iHashCode9 + (num5 == null ? 0 : num5.hashCode())) * 31;
        List<NearbyGeneralBubbleFrequencyBean> list = this.freqKeyArray;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num6 = this.throttleTime;
        int iHashCode12 = (iHashCode11 + (num6 == null ? 0 : num6.hashCode())) * 31;
        List<Integer> list2 = this.commonAvoidDisable;
        int iHashCode13 = (iHashCode12 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<Integer, Integer> map = this.avoidOtherBubbleType;
        int iHashCode14 = (iHashCode13 + (map == null ? 0 : map.hashCode())) * 31;
        Map<Integer, Integer> map2 = this.avoidOtherBubbleTypeSec;
        int iHashCode15 = (iHashCode14 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str6 = this.feedGidInfo;
        int iHashCode16 = (iHashCode15 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.diamondTransInfo;
        int iHashCode17 = (iHashCode16 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num7 = this.firstPullScene;
        int iHashCode18 = (iHashCode17 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str8 = this.commonTransInfo;
        int iHashCode19 = (iHashCode18 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.bubbleTypeCategory;
        int iHashCode20 = (iHashCode19 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.noticeCategory;
        int iHashCode21 = (iHashCode20 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.extraDiamondTrackParam;
        int iHashCode22 = (iHashCode21 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.extraFeedTrackParam;
        int iHashCode23 = (iHashCode22 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.exposeMsg;
        int iHashCode24 = (iHashCode23 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.impressionSvrData;
        int iHashCode25 = (iHashCode24 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Integer num8 = this.priority;
        int iHashCode26 = (iHashCode25 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Long l = this.validTime;
        int iHashCode27 = (iHashCode26 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.redDotRemoveTimestamp;
        int iHashCode28 = (iHashCode27 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.redDotRemoveTime;
        int iHashCode29 = (iHashCode28 + (l3 == null ? 0 : l3.hashCode())) * 31;
        UrlStruct urlStruct = this.bubbleImgUrl;
        int iHashCode30 = (iHashCode29 + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        Integer num9 = this.bubbleImgType;
        int iHashCode31 = (iHashCode30 + (num9 == null ? 0 : num9.hashCode())) * 31;
        UrlStruct urlStruct2 = this.bubbleIconUrl;
        int iHashCode32 = (iHashCode31 + (urlStruct2 == null ? 0 : urlStruct2.hashCode())) * 31;
        Integer num10 = this.bubbleShowDuration;
        int iHashCode33 = (iHashCode32 + (num10 == null ? 0 : num10.hashCode())) * 31;
        String str15 = this.limitUid;
        int iHashCode34 = (iHashCode33 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.limitDid;
        int iHashCode35 = (((((iHashCode34 + (str16 == null ? 0 : str16.hashCode())) * 31) + this.bubbleShowOutClick) * 31) + this.rebootRecoverDot) * 31;
        Integer num11 = this.dotStyle;
        int iHashCode36 = (((((((((iHashCode35 + (num11 == null ? 0 : num11.hashCode())) * 31) + this.removeDotUserChange) * 31) + this.notDotUndertake) * 31) + this.attribute) * 31) + this.dotPriority) * 31;
        String str17 = this.guideContext;
        int iHashCode37 = (iHashCode36 + (str17 == null ? 0 : str17.hashCode())) * 31;
        Integer num12 = this.guideContextTrigger;
        int iHashCode38 = (iHashCode37 + (num12 == null ? 0 : num12.hashCode())) * 31;
        String str18 = this.floatBackInfo;
        int iHashCode39 = (iHashCode38 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.diamondUpdateInfo;
        int iHashCode40 = (iHashCode39 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.forceCity;
        int iHashCode41 = (iHashCode40 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.preTipText;
        int iHashCode42 = (((iHashCode41 + (str21 == null ? 0 : str21.hashCode())) * 31) + this.clearForceCity) * 31;
        NearbyFeedStyleConfig nearbyFeedStyleConfig = this.feedStyleConfig;
        int iHashCode43 = (((iHashCode42 + (nearbyFeedStyleConfig == null ? 0 : nearbyFeedStyleConfig.hashCode())) * 31) + this.rebootRecoverDotConfig.hashCode()) * 31;
        GuideDoubleCheckConfig guideDoubleCheckConfig = this.guideDoubleCheckConfig;
        int iHashCode44 = guideDoubleCheckConfig == null ? 0 : guideDoubleCheckConfig.hashCode();
        long j = this.dotDowngradeTime;
        int i = (((iHashCode43 + iHashCode44) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str22 = this.searchTransInfo;
        int iHashCode45 = (((i + (str22 == null ? 0 : str22.hashCode())) * 31) + this.exposeUploadType) * 31;
        String str23 = this.nearbySubPage;
        int iHashCode46 = (((iHashCode45 + (str23 == null ? 0 : str23.hashCode())) * 31) + this.pageType) * 31;
        String str24 = this.grouponSearchParam;
        int iHashCode47 = (((iHashCode46 + (str24 == null ? 0 : str24.hashCode())) * 31) + this.substitutePageType) * 31;
        String str25 = this.nearbyDotComponentId;
        int iHashCode48 = (iHashCode47 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.grouponDotComponentId;
        int iHashCode49 = (iHashCode48 + (str26 == null ? 0 : str26.hashCode())) * 31;
        BubbleDotOnShowAction bubbleDotOnShowAction = this.onShowAction;
        int iHashCode50 = (((iHashCode49 + (bubbleDotOnShowAction == null ? 0 : bubbleDotOnShowAction.hashCode())) * 31) + this.uploadImpressionScene) * 31;
        String str27 = this.enterBubble;
        int iHashCode51 = (iHashCode50 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.resourceTransInfo;
        int iHashCode52 = (iHashCode51 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.atomicTask;
        int iHashCode53 = (iHashCode52 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.migrateExtra;
        return iHashCode53 + (str30 != null ? str30.hashCode() : 0);
    }

    public String toString() {
        return "NearbyGeneralBubbleStruct(bubbleId=" + this.bubbleId + ", bubbleAction=" + this.bubbleAction + ", type=" + this.type + ", bubbleText=" + this.bubbleText + ", style=" + this.style + ", scene=" + this.scene + ", nearbyBubbleComponentId=" + this.nearbyBubbleComponentId + ", grouponBubbleComponentId=" + this.grouponBubbleComponentId + ", dotText=" + this.dotText + ", sceneType=" + this.sceneType + ", freqKeyArray=" + this.freqKeyArray + ", throttleTime=" + this.throttleTime + ", commonAvoidDisable=" + this.commonAvoidDisable + ", avoidOtherBubbleType=" + this.avoidOtherBubbleType + ", avoidOtherBubbleTypeSec=" + this.avoidOtherBubbleTypeSec + ", feedGidInfo=" + this.feedGidInfo + ", diamondTransInfo=" + this.diamondTransInfo + ", firstPullScene=" + this.firstPullScene + ", commonTransInfo=" + this.commonTransInfo + ", bubbleTypeCategory=" + this.bubbleTypeCategory + ", noticeCategory=" + this.noticeCategory + ", extraDiamondTrackParam=" + this.extraDiamondTrackParam + ", extraFeedTrackParam=" + this.extraFeedTrackParam + ", exposeMsg=" + this.exposeMsg + ", impressionSvrData=" + this.impressionSvrData + ", priority=" + this.priority + ", validTime=" + this.validTime + ", redDotRemoveTimestamp=" + this.redDotRemoveTimestamp + ", redDotRemoveTime=" + this.redDotRemoveTime + ", bubbleImgUrl=" + this.bubbleImgUrl + ", bubbleImgType=" + this.bubbleImgType + ", bubbleIconUrl=" + this.bubbleIconUrl + ", bubbleShowDuration=" + this.bubbleShowDuration + ", limitUid=" + this.limitUid + ", limitDid=" + this.limitDid + ", bubbleShowOutClick=" + this.bubbleShowOutClick + ", rebootRecoverDot=" + this.rebootRecoverDot + ", dotStyle=" + this.dotStyle + ", removeDotUserChange=" + this.removeDotUserChange + ", notDotUndertake=" + this.notDotUndertake + ", attribute=" + this.attribute + ", dotPriority=" + this.dotPriority + ", guideContext=" + this.guideContext + ", guideContextTrigger=" + this.guideContextTrigger + ", floatBackInfo=" + this.floatBackInfo + ", diamondUpdateInfo=" + this.diamondUpdateInfo + ", forceCity=" + this.forceCity + ", preTipText=" + this.preTipText + ", clearForceCity=" + this.clearForceCity + ", feedStyleConfig=" + this.feedStyleConfig + ", rebootRecoverDotConfig=" + this.rebootRecoverDotConfig + ", guideDoubleCheckConfig=" + this.guideDoubleCheckConfig + ", dotDowngradeTime=" + this.dotDowngradeTime + ", searchTransInfo=" + this.searchTransInfo + ", exposeUploadType=" + this.exposeUploadType + ", nearbySubPage=" + this.nearbySubPage + ", pageType=" + this.pageType + ", grouponSearchParam=" + this.grouponSearchParam + ", substitutePageType=" + this.substitutePageType + ", nearbyDotComponentId=" + this.nearbyDotComponentId + ", grouponDotComponentId=" + this.grouponDotComponentId + ", onShowAction=" + this.onShowAction + ", uploadImpressionScene=" + this.uploadImpressionScene + ", enterBubble=" + this.enterBubble + ", resourceTransInfo=" + this.resourceTransInfo + ", atomicTask=" + this.atomicTask + ", migrateExtra=" + this.migrateExtra + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.bubbleId);
        if (this.bubbleAction == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.bubbleAction.intValue());
        }
        if (this.type == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.type.intValue());
        }
        parcel.writeString(this.bubbleText);
        if (this.style == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.style.intValue());
        }
        if (this.scene == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.scene.intValue());
        }
        parcel.writeString(this.nearbyBubbleComponentId);
        parcel.writeString(this.grouponBubbleComponentId);
        parcel.writeString(this.dotText);
        if (this.sceneType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.sceneType.intValue());
        }
        parcel.writeTypedList(this.freqKeyArray);
        if (this.throttleTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.throttleTime.intValue());
        }
        parcel.writeList(this.commonAvoidDisable);
        parcel.writeMap(this.avoidOtherBubbleType);
        parcel.writeMap(this.avoidOtherBubbleTypeSec);
        parcel.writeString(this.feedGidInfo);
        parcel.writeString(this.diamondTransInfo);
        if (this.firstPullScene == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.firstPullScene.intValue());
        }
        parcel.writeString(this.commonTransInfo);
        parcel.writeString(this.bubbleTypeCategory);
        parcel.writeString(this.noticeCategory);
        parcel.writeString(this.extraDiamondTrackParam);
        parcel.writeString(this.extraFeedTrackParam);
        parcel.writeString(this.exposeMsg);
        parcel.writeString(this.impressionSvrData);
        if (this.priority == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.priority.intValue());
        }
        if (this.validTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.validTime.longValue());
        }
        if (this.redDotRemoveTimestamp == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.redDotRemoveTimestamp.longValue());
        }
        if (this.redDotRemoveTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.redDotRemoveTime.longValue());
        }
        parcel.writeParcelable(this.bubbleImgUrl, i);
        if (this.bubbleImgType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.bubbleImgType.intValue());
        }
        parcel.writeParcelable(this.bubbleIconUrl, i);
        if (this.bubbleShowDuration == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.bubbleShowDuration.intValue());
        }
        parcel.writeString(this.limitUid);
        parcel.writeString(this.limitDid);
        parcel.writeInt(this.bubbleShowOutClick);
        parcel.writeInt(this.rebootRecoverDot);
        if (this.dotStyle == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.dotStyle.intValue());
        }
        parcel.writeInt(this.removeDotUserChange);
        parcel.writeInt(this.notDotUndertake);
        parcel.writeInt(this.attribute);
        parcel.writeInt(this.dotPriority);
        parcel.writeString(this.guideContext);
        if (this.guideContextTrigger == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.guideContextTrigger.intValue());
        }
        parcel.writeString(this.floatBackInfo);
        parcel.writeString(this.diamondUpdateInfo);
        parcel.writeString(this.forceCity);
        parcel.writeString(this.preTipText);
        parcel.writeInt(this.clearForceCity);
        parcel.writeParcelable(this.feedStyleConfig, i);
        parcel.writeParcelable(this.rebootRecoverDotConfig, i);
        parcel.writeParcelable(this.guideDoubleCheckConfig, i);
        parcel.writeLong(this.dotDowngradeTime);
        parcel.writeString(this.searchTransInfo);
        parcel.writeInt(this.exposeUploadType);
        parcel.writeString(this.nearbySubPage);
        parcel.writeInt(this.pageType);
        parcel.writeString(this.grouponSearchParam);
        parcel.writeInt(this.substitutePageType);
        parcel.writeString(this.nearbyDotComponentId);
        parcel.writeString(this.grouponDotComponentId);
        parcel.writeParcelable(this.onShowAction, i);
        parcel.writeInt(this.uploadImpressionScene);
        parcel.writeString(this.enterBubble);
        parcel.writeString(this.resourceTransInfo);
        parcel.writeString(this.atomicTask);
        parcel.writeString(this.migrateExtra);
        parcel.writeByte(this.isRebootDot ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.messageGetTime);
        parcel.writeByte(this.isCachedInMemory ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.bubbleShowTime);
    }

    public final String getAtomicTask() {
        return this.atomicTask;
    }

    public final int getAttribute() {
        return this.attribute;
    }

    public final Map<Integer, Integer> getAvoidOtherBubbleType() {
        return this.avoidOtherBubbleType;
    }

    public final Map<Integer, Integer> getAvoidOtherBubbleTypeSec() {
        return this.avoidOtherBubbleTypeSec;
    }

    public final int getBlockStage() {
        return this.blockStage;
    }

    public final Integer getBubbleAction() {
        return this.bubbleAction;
    }

    public final UrlStruct getBubbleIconUrl() {
        return this.bubbleIconUrl;
    }

    public final String getBubbleId() {
        return this.bubbleId;
    }

    public final Integer getBubbleImgType() {
        return this.bubbleImgType;
    }

    public final UrlStruct getBubbleImgUrl() {
        return this.bubbleImgUrl;
    }

    public final Integer getBubbleShowDuration() {
        return this.bubbleShowDuration;
    }

    public final int getBubbleShowOutClick() {
        return this.bubbleShowOutClick;
    }

    public final long getBubbleShowTime() {
        return this.bubbleShowTime;
    }

    public final String getBubbleText() {
        return this.bubbleText;
    }

    public final String getBubbleTypeCategory() {
        return this.bubbleTypeCategory;
    }

    public final String getCanShowInAid() {
        return this.canShowInAid;
    }

    public final int getClearForceCity() {
        return this.clearForceCity;
    }

    public final List<Integer> getCommonAvoidDisable() {
        return this.commonAvoidDisable;
    }

    public final String getCommonTransInfo() {
        return this.commonTransInfo;
    }

    public final String getDiamondTransInfo() {
        return this.diamondTransInfo;
    }

    public final String getDiamondUpdateInfo() {
        return this.diamondUpdateInfo;
    }

    public final long getDotDowngradeTime() {
        return this.dotDowngradeTime;
    }

    public final int getDotPriority() {
        return this.dotPriority;
    }

    public final Integer getDotStyle() {
        return this.dotStyle;
    }

    public final String getDotText() {
        return this.dotText;
    }

    public final String getEnterBubble() {
        return this.enterBubble;
    }

    public final String getExposeMsg() {
        return this.exposeMsg;
    }

    public final int getExposeUploadType() {
        return this.exposeUploadType;
    }

    public final String getExtraDiamondTrackParam() {
        return this.extraDiamondTrackParam;
    }

    public final String getExtraFeedTrackParam() {
        return this.extraFeedTrackParam;
    }

    public final String getFeedGidInfo() {
        return this.feedGidInfo;
    }

    public final NearbyFeedStyleConfig getFeedStyleConfig() {
        return this.feedStyleConfig;
    }

    public final Integer getFirstPullScene() {
        return this.firstPullScene;
    }

    public final String getFloatBackInfo() {
        return this.floatBackInfo;
    }

    public final String getForceCity() {
        return this.forceCity;
    }

    public final List<NearbyGeneralBubbleFrequencyBean> getFreqKeyArray() {
        return this.freqKeyArray;
    }

    public final boolean getFromMsgReach() {
        return this.fromMsgReach;
    }

    public final String getGrouponBubbleComponentId() {
        return this.grouponBubbleComponentId;
    }

    public final String getGrouponDotComponentId() {
        return this.grouponDotComponentId;
    }

    public final String getGrouponSearchParam() {
        return this.grouponSearchParam;
    }

    public final String getGuideContext() {
        return this.guideContext;
    }

    public final Integer getGuideContextTrigger() {
        return this.guideContextTrigger;
    }

    public final GuideDoubleCheckConfig getGuideDoubleCheckConfig() {
        return this.guideDoubleCheckConfig;
    }

    public final String getImpressionSvrData() {
        return this.impressionSvrData;
    }

    public final String getLimitDid() {
        return this.limitDid;
    }

    public final String getLimitUid() {
        return this.limitUid;
    }

    public final long getMessageGetTime() {
        return this.messageGetTime;
    }

    public final String getMigrateExtra() {
        return this.migrateExtra;
    }

    public final String getNearbyBubbleComponentId() {
        return this.nearbyBubbleComponentId;
    }

    public final String getNearbyDotComponentId() {
        return this.nearbyDotComponentId;
    }

    public final String getNearbySubPage() {
        return this.nearbySubPage;
    }

    public final int getNotDotUndertake() {
        return this.notDotUndertake;
    }

    public final String getNoticeCategory() {
        return this.noticeCategory;
    }

    public final BubbleDotOnShowAction getOnShowAction() {
        return this.onShowAction;
    }

    public final int getPageType() {
        return this.pageType;
    }

    public final String getPreTipText() {
        return this.preTipText;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final String getReason() {
        return this.reason;
    }

    public final int getRebootRecoverDot() {
        return this.rebootRecoverDot;
    }

    public final NearbyRebootRecoverDotConfig getRebootRecoverDotConfig() {
        return this.rebootRecoverDotConfig;
    }

    public final Long getRedDotRemoveTime() {
        return this.redDotRemoveTime;
    }

    public final Long getRedDotRemoveTimestamp() {
        return this.redDotRemoveTimestamp;
    }

    public final int getRemoveDotUserChange() {
        return this.removeDotUserChange;
    }

    public final String getResourceTransInfo() {
        return this.resourceTransInfo;
    }

    public final Integer getScene() {
        return this.scene;
    }

    public final Integer getSceneType() {
        return this.sceneType;
    }

    public final String getSearchTransInfo() {
        return this.searchTransInfo;
    }

    public final String getSource() {
        return this.source;
    }

    public final Integer getStyle() {
        return this.style;
    }

    public final int getSubstitutePageType() {
        return this.substitutePageType;
    }

    public final Integer getThrottleTime() {
        return this.throttleTime;
    }

    public final Integer getType() {
        return this.type;
    }

    public final int getUploadImpressionScene() {
        return this.uploadImpressionScene;
    }

    public final Long getValidTime() {
        return this.validTime;
    }

    public final boolean isCachedInMemory() {
        return this.isCachedInMemory;
    }

    public final boolean isDotAfterBubbleDismiss() {
        return this.isDotAfterBubbleDismiss;
    }

    public final boolean isDotAfterDowngrade() {
        return this.isDotAfterDowngrade;
    }

    public final boolean isRebootDot() {
        return this.isRebootDot;
    }

    public NearbyGeneralBubbleStruct(String str, Integer num, Integer num2, String str2, Integer num3, Integer num4, String str3, String str4, String str5, Integer num5, List<NearbyGeneralBubbleFrequencyBean> list, Integer num6, List<Integer> list2, Map<Integer, Integer> map, Map<Integer, Integer> map2, String str6, String str7, Integer num7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Integer num8, Long l, Long l2, Long l3, UrlStruct urlStruct, Integer num9, UrlStruct urlStruct2, Integer num10, String str15, String str16, int i, int i2, Integer num11, int i3, int i4, int i5, int i6, String str17, Integer num12, String str18, String str19, String str20, String str21, int i7, NearbyFeedStyleConfig nearbyFeedStyleConfig, NearbyRebootRecoverDotConfig rebootRecoverDotConfig, GuideDoubleCheckConfig guideDoubleCheckConfig, long j, String str22, int i8, String str23, int i9, String str24, int i10, String str25, String str26, BubbleDotOnShowAction bubbleDotOnShowAction, int i11, String str27, String str28, String str29, String str30) {
        Intrinsics.checkNotNullParameter(rebootRecoverDotConfig, "rebootRecoverDotConfig");
        this.bubbleId = str;
        this.bubbleAction = num;
        this.type = num2;
        this.bubbleText = str2;
        this.style = num3;
        this.scene = num4;
        this.nearbyBubbleComponentId = str3;
        this.grouponBubbleComponentId = str4;
        this.dotText = str5;
        this.sceneType = num5;
        this.freqKeyArray = list;
        this.throttleTime = num6;
        this.commonAvoidDisable = list2;
        this.avoidOtherBubbleType = map;
        this.avoidOtherBubbleTypeSec = map2;
        this.feedGidInfo = str6;
        this.diamondTransInfo = str7;
        this.firstPullScene = num7;
        this.commonTransInfo = str8;
        this.bubbleTypeCategory = str9;
        this.noticeCategory = str10;
        this.extraDiamondTrackParam = str11;
        this.extraFeedTrackParam = str12;
        this.exposeMsg = str13;
        this.impressionSvrData = str14;
        this.priority = num8;
        this.validTime = l;
        this.redDotRemoveTimestamp = l2;
        this.redDotRemoveTime = l3;
        this.bubbleImgUrl = urlStruct;
        this.bubbleImgType = num9;
        this.bubbleIconUrl = urlStruct2;
        this.bubbleShowDuration = num10;
        this.limitUid = str15;
        this.limitDid = str16;
        this.bubbleShowOutClick = i;
        this.rebootRecoverDot = i2;
        this.dotStyle = num11;
        this.removeDotUserChange = i3;
        this.notDotUndertake = i4;
        this.attribute = i5;
        this.dotPriority = i6;
        this.guideContext = str17;
        this.guideContextTrigger = num12;
        this.floatBackInfo = str18;
        this.diamondUpdateInfo = str19;
        this.forceCity = str20;
        this.preTipText = str21;
        this.clearForceCity = i7;
        this.feedStyleConfig = nearbyFeedStyleConfig;
        this.rebootRecoverDotConfig = rebootRecoverDotConfig;
        this.guideDoubleCheckConfig = guideDoubleCheckConfig;
        this.dotDowngradeTime = j;
        this.searchTransInfo = str22;
        this.exposeUploadType = i8;
        this.nearbySubPage = str23;
        this.pageType = i9;
        this.grouponSearchParam = str24;
        this.substitutePageType = i10;
        this.nearbyDotComponentId = str25;
        this.grouponDotComponentId = str26;
        this.onShowAction = bubbleDotOnShowAction;
        this.uploadImpressionScene = i11;
        this.enterBubble = str27;
        this.resourceTransInfo = str28;
        this.atomicTask = str29;
        this.migrateExtra = str30;
        this.source = "unknown";
        this.blockStage = -1;
    }

    public NearbyGeneralBubbleStruct() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, null, 0, 0, 0, 0, null, null, null, null, null, null, 0, null, new NearbyRebootRecoverDotConfig(0), null, 0L, null, 0, null, 0, null, 0, null, null, null, 0, null, null, null, null);
    }

    public final void setAtomicTask(String str) {
        this.atomicTask = str;
    }

    public final void setAttribute(int i) {
        this.attribute = i;
    }

    public final void setAvoidOtherBubbleType(Map<Integer, Integer> map) {
        this.avoidOtherBubbleType = map;
    }

    public final void setAvoidOtherBubbleTypeSec(Map<Integer, Integer> map) {
        this.avoidOtherBubbleTypeSec = map;
    }

    public final void setBlockStage(int i) {
        this.blockStage = i;
    }

    public final void setBubbleAction(Integer num) {
        this.bubbleAction = num;
    }

    public final void setBubbleIconUrl(UrlStruct urlStruct) {
        this.bubbleIconUrl = urlStruct;
    }

    public final void setBubbleId(String str) {
        this.bubbleId = str;
    }

    public final void setBubbleImgType(Integer num) {
        this.bubbleImgType = num;
    }

    public final void setBubbleImgUrl(UrlStruct urlStruct) {
        this.bubbleImgUrl = urlStruct;
    }

    public final void setBubbleShowDuration(Integer num) {
        this.bubbleShowDuration = num;
    }

    public final void setBubbleShowOutClick(int i) {
        this.bubbleShowOutClick = i;
    }

    public final void setBubbleShowTime(long j) {
        this.bubbleShowTime = j;
    }

    public final void setBubbleText(String str) {
        this.bubbleText = str;
    }

    public final void setBubbleTypeCategory(String str) {
        this.bubbleTypeCategory = str;
    }

    public final void setCachedInMemory(boolean z) {
        this.isCachedInMemory = z;
    }

    public final void setCanShowInAid(String str) {
        this.canShowInAid = str;
    }

    public final void setClearForceCity(int i) {
        this.clearForceCity = i;
    }

    public final void setCommonAvoidDisable(List<Integer> list) {
        this.commonAvoidDisable = list;
    }

    public final void setCommonTransInfo(String str) {
        this.commonTransInfo = str;
    }

    public final void setDiamondTransInfo(String str) {
        this.diamondTransInfo = str;
    }

    public final void setDiamondUpdateInfo(String str) {
        this.diamondUpdateInfo = str;
    }

    public final void setDotAfterBubbleDismiss(boolean z) {
        this.isDotAfterBubbleDismiss = z;
    }

    public final void setDotAfterDowngrade(boolean z) {
        this.isDotAfterDowngrade = z;
    }

    public final void setDotDowngradeTime(long j) {
        this.dotDowngradeTime = j;
    }

    public final void setDotPriority(int i) {
        this.dotPriority = i;
    }

    public final void setDotStyle(Integer num) {
        this.dotStyle = num;
    }

    public final void setDotText(String str) {
        this.dotText = str;
    }

    public final void setEnterBubble(String str) {
        this.enterBubble = str;
    }

    public final void setExposeMsg(String str) {
        this.exposeMsg = str;
    }

    public final void setExposeUploadType(int i) {
        this.exposeUploadType = i;
    }

    public final void setExtraDiamondTrackParam(String str) {
        this.extraDiamondTrackParam = str;
    }

    public final void setExtraFeedTrackParam(String str) {
        this.extraFeedTrackParam = str;
    }

    public final void setFeedGidInfo(String str) {
        this.feedGidInfo = str;
    }

    public final void setFeedStyleConfig(NearbyFeedStyleConfig nearbyFeedStyleConfig) {
        this.feedStyleConfig = nearbyFeedStyleConfig;
    }

    public final void setFirstPullScene(Integer num) {
        this.firstPullScene = num;
    }

    public final void setFloatBackInfo(String str) {
        this.floatBackInfo = str;
    }

    public final void setForceCity(String str) {
        this.forceCity = str;
    }

    public final void setFreqKeyArray(List<NearbyGeneralBubbleFrequencyBean> list) {
        this.freqKeyArray = list;
    }

    public final void setFromMsgReach(boolean z) {
        this.fromMsgReach = z;
    }

    public final void setGrouponBubbleComponentId(String str) {
        this.grouponBubbleComponentId = str;
    }

    public final void setGrouponDotComponentId(String str) {
        this.grouponDotComponentId = str;
    }

    public final void setGrouponSearchParam(String str) {
        this.grouponSearchParam = str;
    }

    public final void setGuideContext(String str) {
        this.guideContext = str;
    }

    public final void setGuideContextTrigger(Integer num) {
        this.guideContextTrigger = num;
    }

    public final void setGuideDoubleCheckConfig(GuideDoubleCheckConfig guideDoubleCheckConfig) {
        this.guideDoubleCheckConfig = guideDoubleCheckConfig;
    }

    public final void setImpressionSvrData(String str) {
        this.impressionSvrData = str;
    }

    public final void setLimitDid(String str) {
        this.limitDid = str;
    }

    public final void setLimitUid(String str) {
        this.limitUid = str;
    }

    public final void setMessageGetTime(long j) {
        this.messageGetTime = j;
    }

    public final void setMigrateExtra(String str) {
        this.migrateExtra = str;
    }

    public final void setNearbyBubbleComponentId(String str) {
        this.nearbyBubbleComponentId = str;
    }

    public final void setNearbyDotComponentId(String str) {
        this.nearbyDotComponentId = str;
    }

    public final void setNearbySubPage(String str) {
        this.nearbySubPage = str;
    }

    public final void setNotDotUndertake(int i) {
        this.notDotUndertake = i;
    }

    public final void setNoticeCategory(String str) {
        this.noticeCategory = str;
    }

    public final void setOnShowAction(BubbleDotOnShowAction bubbleDotOnShowAction) {
        this.onShowAction = bubbleDotOnShowAction;
    }

    public final void setPageType(int i) {
        this.pageType = i;
    }

    public final void setPreTipText(String str) {
        this.preTipText = str;
    }

    public final void setPriority(Integer num) {
        this.priority = num;
    }

    public final void setReason(String str) {
        this.reason = str;
    }

    public final void setRebootDot(boolean z) {
        this.isRebootDot = z;
    }

    public final void setRebootRecoverDot(int i) {
        this.rebootRecoverDot = i;
    }

    public final void setRedDotRemoveTime(Long l) {
        this.redDotRemoveTime = l;
    }

    public final void setRedDotRemoveTimestamp(Long l) {
        this.redDotRemoveTimestamp = l;
    }

    public final void setRemoveDotUserChange(int i) {
        this.removeDotUserChange = i;
    }

    public final void setResourceTransInfo(String str) {
        this.resourceTransInfo = str;
    }

    public final void setScene(Integer num) {
        this.scene = num;
    }

    public final void setSceneType(Integer num) {
        this.sceneType = num;
    }

    public final void setSearchTransInfo(String str) {
        this.searchTransInfo = str;
    }

    public final void setStyle(Integer num) {
        this.style = num;
    }

    public final void setSubstitutePageType(int i) {
        this.substitutePageType = i;
    }

    public final void setThrottleTime(Integer num) {
        this.throttleTime = num;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setUploadImpressionScene(int i) {
        this.uploadImpressionScene = i;
    }

    public final void setValidTime(Long l) {
        this.validTime = l;
    }

    public final void setRebootRecoverDotConfig(NearbyRebootRecoverDotConfig nearbyRebootRecoverDotConfig) {
        Intrinsics.checkNotNullParameter(nearbyRebootRecoverDotConfig, "<set-?>");
        this.rebootRecoverDotConfig = nearbyRebootRecoverDotConfig;
    }

    public final void setSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.source = str;
    }

    public final void updateSettingsParams(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        Intrinsics.checkNotNullParameter(nearbyGeneralBubbleStruct, "nearbyGeneralBubbleStruct");
        String str = nearbyGeneralBubbleStruct.bubbleId;
        if (str != null) {
            this.bubbleId = str;
        }
        Integer num = nearbyGeneralBubbleStruct.bubbleAction;
        if (num != null) {
            this.bubbleAction = Integer.valueOf(num.intValue());
        }
        Integer num2 = nearbyGeneralBubbleStruct.type;
        if (num2 != null) {
            this.type = Integer.valueOf(num2.intValue());
        }
        String str2 = nearbyGeneralBubbleStruct.bubbleText;
        if (str2 != null) {
            this.bubbleText = str2;
        }
        Integer num3 = nearbyGeneralBubbleStruct.style;
        if (num3 != null) {
            this.style = Integer.valueOf(num3.intValue());
        }
        Integer num4 = nearbyGeneralBubbleStruct.scene;
        if (num4 != null) {
            this.scene = Integer.valueOf(num4.intValue());
        }
        String str3 = nearbyGeneralBubbleStruct.dotText;
        if (str3 != null) {
            this.dotText = str3;
        }
        List<NearbyGeneralBubbleFrequencyBean> list = nearbyGeneralBubbleStruct.freqKeyArray;
        if (list != null) {
            this.freqKeyArray = list;
        }
        Integer num5 = nearbyGeneralBubbleStruct.throttleTime;
        if (num5 != null) {
            this.throttleTime = Integer.valueOf(num5.intValue());
        }
        List<Integer> list2 = nearbyGeneralBubbleStruct.commonAvoidDisable;
        if (list2 != null) {
            this.commonAvoidDisable = list2;
        }
        Map<Integer, Integer> map = nearbyGeneralBubbleStruct.avoidOtherBubbleType;
        if (map != null) {
            this.avoidOtherBubbleType = map;
        }
        Map<Integer, Integer> map2 = nearbyGeneralBubbleStruct.avoidOtherBubbleTypeSec;
        if (map2 != null) {
            this.avoidOtherBubbleTypeSec = map2;
        }
        String str4 = nearbyGeneralBubbleStruct.feedGidInfo;
        if (str4 != null) {
            this.feedGidInfo = str4;
        }
        String str5 = nearbyGeneralBubbleStruct.diamondTransInfo;
        if (str5 != null) {
            this.diamondTransInfo = str5;
        }
        Integer num6 = nearbyGeneralBubbleStruct.firstPullScene;
        if (num6 != null) {
            this.firstPullScene = Integer.valueOf(num6.intValue());
        }
        String str6 = nearbyGeneralBubbleStruct.commonTransInfo;
        if (str6 != null) {
            this.commonTransInfo = str6;
        }
        String str7 = nearbyGeneralBubbleStruct.bubbleTypeCategory;
        if (str7 != null) {
            this.bubbleTypeCategory = str7;
        }
        String str8 = nearbyGeneralBubbleStruct.noticeCategory;
        if (str8 != null) {
            this.noticeCategory = str8;
        }
        String str9 = nearbyGeneralBubbleStruct.extraDiamondTrackParam;
        if (str9 != null) {
            this.extraDiamondTrackParam = str9;
        }
        String str10 = nearbyGeneralBubbleStruct.extraFeedTrackParam;
        if (str10 != null) {
            this.extraFeedTrackParam = str10;
        }
        String str11 = nearbyGeneralBubbleStruct.exposeMsg;
        if (str11 != null) {
            this.exposeMsg = str11;
        }
        Integer num7 = nearbyGeneralBubbleStruct.priority;
        if (num7 != null) {
            this.priority = Integer.valueOf(num7.intValue());
        }
        Long l = nearbyGeneralBubbleStruct.validTime;
        if (l != null) {
            this.validTime = Long.valueOf(l.longValue());
        }
        Long l2 = nearbyGeneralBubbleStruct.redDotRemoveTimestamp;
        if (l2 != null) {
            this.redDotRemoveTimestamp = Long.valueOf(l2.longValue());
        }
        Long l3 = nearbyGeneralBubbleStruct.redDotRemoveTime;
        if (l3 != null) {
            this.redDotRemoveTime = Long.valueOf(l3.longValue());
        }
        UrlStruct urlStruct = nearbyGeneralBubbleStruct.bubbleImgUrl;
        if (urlStruct != null) {
            this.bubbleImgUrl = urlStruct;
        }
        Integer num8 = nearbyGeneralBubbleStruct.bubbleImgType;
        if (num8 != null) {
            this.bubbleImgType = Integer.valueOf(num8.intValue());
        }
        UrlStruct urlStruct2 = nearbyGeneralBubbleStruct.bubbleIconUrl;
        if (urlStruct2 != null) {
            this.bubbleIconUrl = urlStruct2;
        }
        Integer num9 = nearbyGeneralBubbleStruct.bubbleShowDuration;
        if (num9 != null) {
            this.bubbleShowDuration = Integer.valueOf(num9.intValue());
        }
        BubbleDotOnShowAction bubbleDotOnShowAction = nearbyGeneralBubbleStruct.onShowAction;
        if (bubbleDotOnShowAction != null) {
            this.onShowAction = bubbleDotOnShowAction;
        }
        this.uploadImpressionScene = nearbyGeneralBubbleStruct.uploadImpressionScene;
    }

    public NearbyGeneralBubbleStruct(Parcel parcel) {
        boolean z;
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, null, 0, 0, 0, 0, null, null, null, null, null, null, 0, null, new NearbyRebootRecoverDotConfig(0), null, 0L, null, 0, null, 0, null, 0, null, null, null, 0, null, null, null, null);
        this.bubbleId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.bubbleAction = null;
        } else {
            this.bubbleAction = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.type = null;
        } else {
            this.type = Integer.valueOf(parcel.readInt());
        }
        this.bubbleText = parcel.readString();
        if (parcel.readByte() == 0) {
            this.style = null;
        } else {
            this.style = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.scene = null;
        } else {
            this.scene = Integer.valueOf(parcel.readInt());
        }
        this.nearbyBubbleComponentId = parcel.readString();
        this.grouponBubbleComponentId = parcel.readString();
        this.dotText = parcel.readString();
        if (parcel.readByte() == 0) {
            this.sceneType = null;
        } else {
            this.sceneType = Integer.valueOf(parcel.readInt());
        }
        this.freqKeyArray = parcel.createTypedArrayList(NearbyGeneralBubbleFrequencyBean.CREATOR);
        if (parcel.readByte() == 0) {
            this.throttleTime = null;
        } else {
            this.throttleTime = Integer.valueOf(parcel.readInt());
        }
        this.commonAvoidDisable = parcel.readArrayList(NearbyGeneralBubbleStruct.class.getClassLoader());
        this.avoidOtherBubbleType = parcel.readHashMap(NearbyGeneralBubbleStruct.class.getClassLoader());
        this.avoidOtherBubbleTypeSec = parcel.readHashMap(NearbyGeneralBubbleStruct.class.getClassLoader());
        this.feedGidInfo = parcel.readString();
        this.diamondTransInfo = parcel.readString();
        if (parcel.readByte() == 0) {
            this.firstPullScene = null;
        } else {
            this.firstPullScene = Integer.valueOf(parcel.readInt());
        }
        this.commonTransInfo = parcel.readString();
        this.bubbleTypeCategory = parcel.readString();
        this.noticeCategory = parcel.readString();
        this.extraDiamondTrackParam = parcel.readString();
        this.extraFeedTrackParam = parcel.readString();
        this.exposeMsg = parcel.readString();
        this.impressionSvrData = parcel.readString();
        if (parcel.readByte() == 0) {
            this.priority = null;
        } else {
            this.priority = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.validTime = null;
        } else {
            this.validTime = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.redDotRemoveTimestamp = null;
        } else {
            this.redDotRemoveTimestamp = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.redDotRemoveTime = null;
        } else {
            this.redDotRemoveTime = Long.valueOf(parcel.readLong());
        }
        this.bubbleImgUrl = (UrlStruct) parcel.readParcelable(UrlStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.bubbleImgType = null;
        } else {
            this.bubbleImgType = Integer.valueOf(parcel.readInt());
        }
        this.bubbleIconUrl = (UrlStruct) parcel.readParcelable(UrlStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.bubbleShowDuration = null;
        } else {
            this.bubbleShowDuration = Integer.valueOf(parcel.readInt());
        }
        this.limitUid = parcel.readString();
        this.limitDid = parcel.readString();
        this.bubbleShowOutClick = parcel.readInt();
        this.rebootRecoverDot = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.dotStyle = null;
        } else {
            this.dotStyle = Integer.valueOf(parcel.readInt());
        }
        this.removeDotUserChange = parcel.readInt();
        this.notDotUndertake = parcel.readInt();
        this.attribute = parcel.readInt();
        this.dotPriority = parcel.readInt();
        this.guideContext = parcel.readString();
        if (parcel.readByte() == 0) {
            this.guideContextTrigger = null;
        } else {
            this.guideContextTrigger = Integer.valueOf(parcel.readInt());
        }
        this.floatBackInfo = parcel.readString();
        this.diamondUpdateInfo = parcel.readString();
        this.forceCity = parcel.readString();
        this.preTipText = parcel.readString();
        this.clearForceCity = parcel.readInt();
        this.feedStyleConfig = (NearbyFeedStyleConfig) parcel.readParcelable(NearbyFeedStyleConfig.class.getClassLoader());
        this.rebootRecoverDotConfig = (NearbyRebootRecoverDotConfig) parcel.readParcelable(NearbyRebootRecoverDotConfig.class.getClassLoader());
        this.guideDoubleCheckConfig = (GuideDoubleCheckConfig) parcel.readParcelable(GuideDoubleCheckConfig.class.getClassLoader());
        this.dotDowngradeTime = parcel.readLong();
        this.searchTransInfo = parcel.readString();
        this.exposeUploadType = parcel.readInt();
        this.nearbySubPage = parcel.readString();
        this.pageType = parcel.readInt();
        this.grouponSearchParam = parcel.readString();
        this.substitutePageType = parcel.readInt();
        this.nearbyDotComponentId = parcel.readString();
        this.grouponDotComponentId = parcel.readString();
        this.onShowAction = (BubbleDotOnShowAction) parcel.readParcelable(BubbleDotOnShowAction.class.getClassLoader());
        this.uploadImpressionScene = parcel.readInt();
        this.enterBubble = parcel.readString();
        this.resourceTransInfo = parcel.readString();
        this.atomicTask = parcel.readString();
        this.migrateExtra = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isRebootDot = z;
        this.messageGetTime = parcel.readLong();
        this.isCachedInMemory = parcel.readByte() != 0;
        this.bubbleShowTime = parcel.readLong();
    }
}
