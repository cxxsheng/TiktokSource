package com.ss.ugc.aweme.creative;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ReportModel implements Serializable {

    @SerializedName("activity_extra_json")
    public String activityExtraJson;

    @SerializedName("activity_feed_json")
    public String activityFeedJson;

    @SerializedName("activity_mob_json")
    public String activityMobJson;

    @SerializedName("album_material_source")
    public String albumMaterialSource;

    @SerializedName("comment_highlight_text")
    public String commentHighlightText;

    @SerializedName("comment_item_id")
    public String commentItemId;

    @SerializedName("comment_item_user_id")
    public String commentItemUserId;

    @SerializedName("comment_type")
    public String commentType;

    @SerializedName("content_source")
    public String contentSource;

    @SerializedName("content_type")
    public String contentType;

    @SerializedName("core_track_params")
    public Map<String, String> coreTrackParams;

    @SerializedName("creation_model")
    public CreationModel creationModel;

    @SerializedName("creative_recommendmob_model")
    public CreativeRecommendMobModel creativeRecommendmobModel;

    @SerializedName("draft_id")
    public int draftId;

    @SerializedName("dynamic_activity_id")
    public String dynamicActivityId;

    @SerializedName("ec_params")
    public String ecParams;

    @SerializedName("enter_detail_method")
    public String enterDetailMethod;

    @SerializedName("enter_music_detail_method")
    public String enterMusicDetailMethod;

    @SerializedName("enter_mv_detail_method")
    public String enterMvDetailMethod;

    @SerializedName("enter_prop_detail_method")
    public String enterPropDetailMethod;

    @SerializedName("flash_mob_extra_data")
    public FlashMobExtraData flashMobExtraData;

    @SerializedName("flash_mob_struct")
    public InteractStickerStruct flashMobStruct;

    @SerializedName("follow_item_id")
    public String followItemId;

    @SerializedName("from_group_id")
    public String fromGroupId;

    @SerializedName("hashtag_struct")
    public InteractStickerStruct hashtagStruct;

    @SerializedName("hot_music_chart_params")
    public Map<String, String> hotMusicChartParams;

    @SerializedName("image_comment_id")
    public String imageCommentId;

    @SerializedName("image_comment_version")
    public String imageCommentVersion;

    @SerializedName("is_beautify")
    public String isBeautify;

    @SerializedName("is_hands_free")
    public Boolean isHandsFree;

    @SerializedName("is_hold_capcut_cover")
    public Boolean isHoldCapcutCover;

    @SerializedName("is_silent_publish")
    public boolean isSilentPublish;

    @SerializedName("last_item_id")
    public String lastItemId;

    @SerializedName("lite_video_diary_model")
    public LiteVideoDiaryModel liteVideoDiaryModel;

    @SerializedName("magic3")
    public MagicReportData magic3;

    @SerializedName("material_info")
    public String materialInfo;

    @SerializedName("non_commerce_anchor_str")
    public String nonCommerceAnchorStr;

    @SerializedName("original_from_music_id")
    public String originalFromMusicId;

    @SerializedName("original_from_mv_id")
    public String originalFromMvId;

    @SerializedName("passthough_mob_params")
    public Map<String, String> passthoughMobParams;

    @SerializedName("previous_tab")
    public Integer previousTab;

    @SerializedName("publish_reason")
    public String publishReason;

    @SerializedName("publish_title_tpl")
    public String publishTitleTpl;

    @SerializedName("publish_track_json")
    public Map<String, String> publishTrackJson;

    @SerializedName("restore_crash_source")
    public String restoreCrashSource;

    @SerializedName("search_clue_id")
    public String searchClueId;

    @SerializedName("search_params")
    public SearchParams searchParams;

    @SerializedName("selected_method")
    public String selectedMethod;

    @SerializedName("share_from_key")
    public String shareFromKey;

    @SerializedName("share_from_type")
    public String shareFromType;

    @SerializedName("shoot_enter_from")
    public String shootEnterFrom;

    @SerializedName("shoot_enter_method")
    public String shootEnterMethod;

    @SerializedName("shoot_ratio")
    public Integer shootRatio;

    @SerializedName("shoot_way")
    public String shootWay;

    @SerializedName("template_model_sticker_edited")
    public Boolean templateModelStickerEdited;

    @SerializedName("template_params")
    public TemplateParams templateParams;

    @SerializedName("today_in_past")
    public String todayInPast;

    @SerializedName("track_params")
    public String trackParams;

    @SerializedName("video_quality_params")
    public VideoQualityParams videoQualityParams;

    public final String getActivityExtraJson() {
        return this.activityExtraJson;
    }

    public final String getActivityFeedJson() {
        return this.activityFeedJson;
    }

    public final String getActivityMobJson() {
        return this.activityMobJson;
    }

    public final String getAlbumMaterialSource() {
        return this.albumMaterialSource;
    }

    public final String getCommentHighlightText() {
        return this.commentHighlightText;
    }

    public final String getCommentItemId() {
        return this.commentItemId;
    }

    public final String getCommentItemUserId() {
        return this.commentItemUserId;
    }

    public final String getCommentType() {
        return this.commentType;
    }

    public final String getContentSource() {
        return this.contentSource;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final Map<String, String> getCoreTrackParams() {
        return this.coreTrackParams;
    }

    public final CreationModel getCreationModel() {
        return this.creationModel;
    }

    public final CreativeRecommendMobModel getCreativeRecommendmobModel() {
        return this.creativeRecommendmobModel;
    }

    public final int getDraftId() {
        return this.draftId;
    }

    public final String getDynamicActivityId() {
        return this.dynamicActivityId;
    }

    public final String getEcParams() {
        return this.ecParams;
    }

    public final String getEnterDetailMethod() {
        return this.enterDetailMethod;
    }

    public final String getEnterMusicDetailMethod() {
        return this.enterMusicDetailMethod;
    }

    public final String getEnterMvDetailMethod() {
        return this.enterMvDetailMethod;
    }

    public final String getEnterPropDetailMethod() {
        return this.enterPropDetailMethod;
    }

    public final FlashMobExtraData getFlashMobExtraData() {
        return this.flashMobExtraData;
    }

    public final InteractStickerStruct getFlashMobStruct() {
        return this.flashMobStruct;
    }

    public final String getFollowItemId() {
        return this.followItemId;
    }

    public final String getFromGroupId() {
        return this.fromGroupId;
    }

    public final InteractStickerStruct getHashtagStruct() {
        return this.hashtagStruct;
    }

    public final Map<String, String> getHotMusicChartParams() {
        return this.hotMusicChartParams;
    }

    public final String getImageCommentId() {
        return this.imageCommentId;
    }

    public final String getImageCommentVersion() {
        return this.imageCommentVersion;
    }

    public final String getLastItemId() {
        return this.lastItemId;
    }

    public final LiteVideoDiaryModel getLiteVideoDiaryModel() {
        return this.liteVideoDiaryModel;
    }

    public final MagicReportData getMagic3() {
        return this.magic3;
    }

    public final String getMaterialInfo() {
        return this.materialInfo;
    }

    public final String getNonCommerceAnchorStr() {
        return this.nonCommerceAnchorStr;
    }

    public final String getOriginalFromMusicId() {
        return this.originalFromMusicId;
    }

    public final String getOriginalFromMvId() {
        return this.originalFromMvId;
    }

    public final Map<String, String> getPassthoughMobParams() {
        return this.passthoughMobParams;
    }

    public final Integer getPreviousTab() {
        return this.previousTab;
    }

    public final String getPublishReason() {
        return this.publishReason;
    }

    public final String getPublishTitleTpl() {
        return this.publishTitleTpl;
    }

    public final Map<String, String> getPublishTrackJson() {
        return this.publishTrackJson;
    }

    public final String getRestoreCrashSource() {
        return this.restoreCrashSource;
    }

    public final String getSearchClueId() {
        return this.searchClueId;
    }

    public final SearchParams getSearchParams() {
        return this.searchParams;
    }

    public final String getSelectedMethod() {
        return this.selectedMethod;
    }

    public final String getShareFromKey() {
        return this.shareFromKey;
    }

    public final String getShareFromType() {
        return this.shareFromType;
    }

    public final String getShootEnterFrom() {
        return this.shootEnterFrom;
    }

    public final String getShootEnterMethod() {
        return this.shootEnterMethod;
    }

    public final Integer getShootRatio() {
        return this.shootRatio;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final Boolean getTemplateModelStickerEdited() {
        return this.templateModelStickerEdited;
    }

    public final TemplateParams getTemplateParams() {
        return this.templateParams;
    }

    public final String getTodayInPast() {
        return this.todayInPast;
    }

    public final String getTrackParams() {
        return this.trackParams;
    }

    public final VideoQualityParams getVideoQualityParams() {
        return this.videoQualityParams;
    }

    public final String isBeautify() {
        return this.isBeautify;
    }

    public final Boolean isHandsFree() {
        return this.isHandsFree;
    }

    public final Boolean isHoldCapcutCover() {
        return this.isHoldCapcutCover;
    }

    public final boolean isSilentPublish() {
        return this.isSilentPublish;
    }

    public ReportModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, null, null, null, null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, null, null, null, null, null, null, null, null);
    }

    public final void setActivityExtraJson(String str) {
        this.activityExtraJson = str;
    }

    public final void setActivityFeedJson(String str) {
        this.activityFeedJson = str;
    }

    public final void setActivityMobJson(String str) {
        this.activityMobJson = str;
    }

    public final void setAlbumMaterialSource(String str) {
        this.albumMaterialSource = str;
    }

    public final void setBeautify(String str) {
        this.isBeautify = str;
    }

    public final void setCommentHighlightText(String str) {
        this.commentHighlightText = str;
    }

    public final void setCommentItemId(String str) {
        this.commentItemId = str;
    }

    public final void setCommentItemUserId(String str) {
        this.commentItemUserId = str;
    }

    public final void setCommentType(String str) {
        this.commentType = str;
    }

    public final void setContentSource(String str) {
        this.contentSource = str;
    }

    public final void setContentType(String str) {
        this.contentType = str;
    }

    public final void setCreationModel(CreationModel creationModel) {
        this.creationModel = creationModel;
    }

    public final void setCreativeRecommendmobModel(CreativeRecommendMobModel creativeRecommendMobModel) {
        this.creativeRecommendmobModel = creativeRecommendMobModel;
    }

    public final void setDraftId(int i) {
        this.draftId = i;
    }

    public final void setDynamicActivityId(String str) {
        this.dynamicActivityId = str;
    }

    public final void setEcParams(String str) {
        this.ecParams = str;
    }

    public final void setEnterDetailMethod(String str) {
        this.enterDetailMethod = str;
    }

    public final void setEnterMusicDetailMethod(String str) {
        this.enterMusicDetailMethod = str;
    }

    public final void setEnterMvDetailMethod(String str) {
        this.enterMvDetailMethod = str;
    }

    public final void setEnterPropDetailMethod(String str) {
        this.enterPropDetailMethod = str;
    }

    public final void setFlashMobExtraData(FlashMobExtraData flashMobExtraData) {
        this.flashMobExtraData = flashMobExtraData;
    }

    public final void setFlashMobStruct(InteractStickerStruct interactStickerStruct) {
        this.flashMobStruct = interactStickerStruct;
    }

    public final void setFollowItemId(String str) {
        this.followItemId = str;
    }

    public final void setFromGroupId(String str) {
        this.fromGroupId = str;
    }

    public final void setHandsFree(Boolean bool) {
        this.isHandsFree = bool;
    }

    public final void setHashtagStruct(InteractStickerStruct interactStickerStruct) {
        this.hashtagStruct = interactStickerStruct;
    }

    public final void setHoldCapcutCover(Boolean bool) {
        this.isHoldCapcutCover = bool;
    }

    public final void setImageCommentId(String str) {
        this.imageCommentId = str;
    }

    public final void setImageCommentVersion(String str) {
        this.imageCommentVersion = str;
    }

    public final void setLastItemId(String str) {
        this.lastItemId = str;
    }

    public final void setLiteVideoDiaryModel(LiteVideoDiaryModel liteVideoDiaryModel) {
        this.liteVideoDiaryModel = liteVideoDiaryModel;
    }

    public final void setMagic3(MagicReportData magicReportData) {
        this.magic3 = magicReportData;
    }

    public final void setMaterialInfo(String str) {
        this.materialInfo = str;
    }

    public final void setNonCommerceAnchorStr(String str) {
        this.nonCommerceAnchorStr = str;
    }

    public final void setOriginalFromMusicId(String str) {
        this.originalFromMusicId = str;
    }

    public final void setOriginalFromMvId(String str) {
        this.originalFromMvId = str;
    }

    public final void setPreviousTab(Integer num) {
        this.previousTab = num;
    }

    public final void setPublishReason(String str) {
        this.publishReason = str;
    }

    public final void setPublishTitleTpl(String str) {
        this.publishTitleTpl = str;
    }

    public final void setRestoreCrashSource(String str) {
        this.restoreCrashSource = str;
    }

    public final void setSearchClueId(String str) {
        this.searchClueId = str;
    }

    public final void setSearchParams(SearchParams searchParams) {
        this.searchParams = searchParams;
    }

    public final void setSelectedMethod(String str) {
        this.selectedMethod = str;
    }

    public final void setShareFromKey(String str) {
        this.shareFromKey = str;
    }

    public final void setShareFromType(String str) {
        this.shareFromType = str;
    }

    public final void setShootEnterFrom(String str) {
        this.shootEnterFrom = str;
    }

    public final void setShootEnterMethod(String str) {
        this.shootEnterMethod = str;
    }

    public final void setShootRatio(Integer num) {
        this.shootRatio = num;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public final void setSilentPublish(boolean z) {
        this.isSilentPublish = z;
    }

    public final void setTemplateModelStickerEdited(Boolean bool) {
        this.templateModelStickerEdited = bool;
    }

    public final void setTemplateParams(TemplateParams templateParams) {
        this.templateParams = templateParams;
    }

    public final void setTodayInPast(String str) {
        this.todayInPast = str;
    }

    public final void setTrackParams(String str) {
        this.trackParams = str;
    }

    public final void setVideoQualityParams(VideoQualityParams videoQualityParams) {
        this.videoQualityParams = videoQualityParams;
    }

    public final void setCoreTrackParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.coreTrackParams = map;
    }

    public final void setHotMusicChartParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.hotMusicChartParams = map;
    }

    public final void setPassthoughMobParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.passthoughMobParams = map;
    }

    public final void setPublishTrackJson(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.publishTrackJson = map;
    }

    public ReportModel(String str, String str2, String str3, String str4, MagicReportData magicReportData, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, boolean z, String str13, String str14, String str15, SearchParams searchParams, String str16, Boolean bool, String str17, String str18, LiteVideoDiaryModel liteVideoDiaryModel, String str19, VideoQualityParams videoQualityParams, Map<String, String> publishTrackJson, InteractStickerStruct interactStickerStruct, FlashMobExtraData flashMobExtraData, String str20, TemplateParams templateParams, String str21, String str22, String str23, String str24, Map<String, String> hotMusicChartParams, Integer num, String str25, String str26, String str27, String str28, String str29, CreationModel creationModel, CreativeRecommendMobModel creativeRecommendMobModel, String str30, String str31, String str32, String str33, Map<String, String> passthoughMobParams, Map<String, String> coreTrackParams, Integer num2, Boolean bool2, String str34, Boolean bool3, String str35, String str36, InteractStickerStruct interactStickerStruct2, String str37, String str38) {
        Intrinsics.checkNotNullParameter(publishTrackJson, "publishTrackJson");
        Intrinsics.checkNotNullParameter(hotMusicChartParams, "hotMusicChartParams");
        Intrinsics.checkNotNullParameter(passthoughMobParams, "passthoughMobParams");
        Intrinsics.checkNotNullParameter(coreTrackParams, "coreTrackParams");
        this.shootWay = str;
        this.selectedMethod = str2;
        this.shootEnterFrom = str3;
        this.searchClueId = str4;
        this.magic3 = magicReportData;
        this.activityMobJson = str5;
        this.trackParams = str6;
        this.contentType = str7;
        this.contentSource = str8;
        this.lastItemId = str9;
        this.originalFromMusicId = str10;
        this.originalFromMvId = str11;
        this.activityExtraJson = str12;
        this.draftId = i;
        this.isSilentPublish = z;
        this.ecParams = str13;
        this.albumMaterialSource = str14;
        this.isBeautify = str15;
        this.searchParams = searchParams;
        this.dynamicActivityId = str16;
        this.isHandsFree = bool;
        this.activityFeedJson = str17;
        this.nonCommerceAnchorStr = str18;
        this.liteVideoDiaryModel = liteVideoDiaryModel;
        this.publishTitleTpl = str19;
        this.videoQualityParams = videoQualityParams;
        this.publishTrackJson = publishTrackJson;
        this.flashMobStruct = interactStickerStruct;
        this.flashMobExtraData = flashMobExtraData;
        this.fromGroupId = str20;
        this.templateParams = templateParams;
        this.shareFromKey = str21;
        this.shareFromType = str22;
        this.publishReason = str23;
        this.shootEnterMethod = str24;
        this.hotMusicChartParams = hotMusicChartParams;
        this.shootRatio = num;
        this.imageCommentId = str25;
        this.commentItemId = str26;
        this.commentItemUserId = str27;
        this.imageCommentVersion = str28;
        this.todayInPast = str29;
        this.creationModel = creationModel;
        this.creativeRecommendmobModel = creativeRecommendMobModel;
        this.enterDetailMethod = str30;
        this.enterMusicDetailMethod = str31;
        this.enterPropDetailMethod = str32;
        this.enterMvDetailMethod = str33;
        this.passthoughMobParams = passthoughMobParams;
        this.coreTrackParams = coreTrackParams;
        this.previousTab = num2;
        this.templateModelStickerEdited = bool2;
        this.restoreCrashSource = str34;
        this.isHoldCapcutCover = bool3;
        this.materialInfo = str35;
        this.followItemId = str36;
        this.hashtagStruct = interactStickerStruct2;
        this.commentType = str37;
        this.commentHighlightText = str38;
    }
}
