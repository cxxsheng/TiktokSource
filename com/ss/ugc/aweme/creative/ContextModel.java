package com.ss.ugc.aweme.creative;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ContextModel implements Serializable {

    @SerializedName("activity_task_token")
    public String activityTaskToken;

    @SerializedName("activity_video_type")
    public int activityVideoType;

    @SerializedName("applied_prop_auto_sticker")
    public Boolean appliedPropAutoSticker;

    @SerializedName("containBackgroundVideo")
    public boolean containbackgroundvideo;

    @SerializedName("continue_edit_scene")
    public int continueEditScene;

    @SerializedName("create_app_version")
    public String createAppVersion;

    @SerializedName("creation_id")
    public String creationId;

    @SerializedName("current_zoom_value")
    public Float currentZoomValue;

    @SerializedName("disable_add_thumbnail")
    public Boolean disableAddThumbnail;

    @SerializedName("draft_type")
    public int draftType;

    @SerializedName("edit_page_bottom_button_style")
    public int editPageBottomButtonStyle;

    @SerializedName("enable_music_sync")
    public Boolean enableMusicSync;

    @SerializedName("enable_optimized_ratio_mask")
    public int enableOptimizedRatioMask;

    @SerializedName("is_classic_mv_mode")
    public boolean isClassicMvMode;

    @SerializedName("is_from_composer")
    public Boolean isFromComposer;

    @SerializedName("is_multi_images_auto_play")
    public Boolean isMultiImagesAutoPlay;

    @SerializedName("is_photo_mv_mode")
    public boolean isPhotoMvMode;

    @SerializedName("is_publish_extract_cover_need_us_ve")
    public Boolean isPublishExtractCoverNeedUsVe;

    @SerializedName("is_single_template")
    public int isSingleTemplate;

    @SerializedName("is_skip_edit_extract_cover")
    public boolean isSkipEditExtractCover;

    @SerializedName("is_story_video_record_mode")
    public boolean isStoryVideoRecordMode;

    @SerializedName("is_video_composer_creation")
    public boolean isVideoComposerCreation;

    @SerializedName("is_video_record_to_editframe_optimized")
    public int isVideoRecordToEditframeOptimized;

    @SerializedName("last_gid_id")
    public String lastGidId;

    @SerializedName("last_group_id")
    public String lastGroupId;

    @SerializedName("max_duration")
    public double maxDuration;

    @SerializedName("music_origin_mutually_exclusive")
    public boolean musicOriginMutuallyExclusive;

    @SerializedName("music_sync_mode")
    public Boolean musicSyncMode;

    @SerializedName("need_save_draft")
    public Boolean needSaveDraft;

    @SerializedName("need_show_choose_music_scene")
    public Boolean needShowChooseMusicScene;

    @SerializedName("open_music_beats")
    public Boolean openMusicBeats;

    @SerializedName("origin_avatar_uri")
    public String originAvatarUri;

    @SerializedName("original")
    public int original;

    @SerializedName("original_gid_distance")
    public Integer originalGidDistance;

    @SerializedName("original_group_id")
    public String originalGroupId;

    @SerializedName("photo_count_down_mob_params")
    public Map<String, String> photoCountDownMobParams;

    @SerializedName("publish_state")
    public int publishState;

    @SerializedName("record_mode")
    public int recordMode;

    @SerializedName("record_orientation_type")
    public Integer recordOrientationType;

    @SerializedName("shoot_mode")
    public int shootMode;

    @SerializedName("tracker_device_orientation_type")
    public Integer trackerDeviceOrientationType;

    @SerializedName("video_length_mode")
    public int videoLengthMode;

    @SerializedName("video_type")
    public int videoType;

    public final String getActivityTaskToken() {
        return this.activityTaskToken;
    }

    public final int getActivityVideoType() {
        return this.activityVideoType;
    }

    public final Boolean getAppliedPropAutoSticker() {
        return this.appliedPropAutoSticker;
    }

    public final boolean getContainbackgroundvideo() {
        return this.containbackgroundvideo;
    }

    public final int getContinueEditScene() {
        return this.continueEditScene;
    }

    public final String getCreateAppVersion() {
        return this.createAppVersion;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final Float getCurrentZoomValue() {
        return this.currentZoomValue;
    }

    public final Boolean getDisableAddThumbnail() {
        return this.disableAddThumbnail;
    }

    public final int getDraftType() {
        return this.draftType;
    }

    public final int getEditPageBottomButtonStyle() {
        return this.editPageBottomButtonStyle;
    }

    public final Boolean getEnableMusicSync() {
        return this.enableMusicSync;
    }

    public final int getEnableOptimizedRatioMask() {
        return this.enableOptimizedRatioMask;
    }

    public final String getLastGidId() {
        return this.lastGidId;
    }

    public final String getLastGroupId() {
        return this.lastGroupId;
    }

    public final double getMaxDuration() {
        return this.maxDuration;
    }

    public final boolean getMusicOriginMutuallyExclusive() {
        return this.musicOriginMutuallyExclusive;
    }

    public final Boolean getMusicSyncMode() {
        return this.musicSyncMode;
    }

    public final Boolean getNeedSaveDraft() {
        return this.needSaveDraft;
    }

    public final Boolean getNeedShowChooseMusicScene() {
        return this.needShowChooseMusicScene;
    }

    public final Boolean getOpenMusicBeats() {
        return this.openMusicBeats;
    }

    public final String getOriginAvatarUri() {
        return this.originAvatarUri;
    }

    public final int getOriginal() {
        return this.original;
    }

    public final Integer getOriginalGidDistance() {
        return this.originalGidDistance;
    }

    public final String getOriginalGroupId() {
        return this.originalGroupId;
    }

    public final Map<String, String> getPhotoCountDownMobParams() {
        return this.photoCountDownMobParams;
    }

    public final int getPublishState() {
        return this.publishState;
    }

    public final int getRecordMode() {
        return this.recordMode;
    }

    public final Integer getRecordOrientationType() {
        return this.recordOrientationType;
    }

    public final int getShootMode() {
        return this.shootMode;
    }

    public final Integer getTrackerDeviceOrientationType() {
        return this.trackerDeviceOrientationType;
    }

    public final int getVideoLengthMode() {
        return this.videoLengthMode;
    }

    public final int getVideoType() {
        return this.videoType;
    }

    public final boolean isClassicMvMode() {
        return this.isClassicMvMode;
    }

    public final Boolean isFromComposer() {
        return this.isFromComposer;
    }

    public final Boolean isMultiImagesAutoPlay() {
        return this.isMultiImagesAutoPlay;
    }

    public final boolean isPhotoMvMode() {
        return this.isPhotoMvMode;
    }

    public final Boolean isPublishExtractCoverNeedUsVe() {
        return this.isPublishExtractCoverNeedUsVe;
    }

    public final int isSingleTemplate() {
        return this.isSingleTemplate;
    }

    public final boolean isSkipEditExtractCover() {
        return this.isSkipEditExtractCover;
    }

    public final boolean isStoryVideoRecordMode() {
        return this.isStoryVideoRecordMode;
    }

    public final boolean isVideoComposerCreation() {
        return this.isVideoComposerCreation;
    }

    public final int isVideoRecordToEditframeOptimized() {
        return this.isVideoRecordToEditframeOptimized;
    }

    public ContextModel() {
        this(null, null, 0, -1, 0.0d, 0, false, -1, false, false, 0, 0, 0, 0, null, null, null, null, false, null, null, null, null, -1, 0, false, 0, null, null, 0, null, false, null, null, 0, null, null, null, null, null, null, new LinkedHashMap(), true);
    }

    public final void setActivityTaskToken(String str) {
        this.activityTaskToken = str;
    }

    public final void setActivityVideoType(int i) {
        this.activityVideoType = i;
    }

    public final void setAppliedPropAutoSticker(Boolean bool) {
        this.appliedPropAutoSticker = bool;
    }

    public final void setClassicMvMode(boolean z) {
        this.isClassicMvMode = z;
    }

    public final void setContainbackgroundvideo(boolean z) {
        this.containbackgroundvideo = z;
    }

    public final void setContinueEditScene(int i) {
        this.continueEditScene = i;
    }

    public final void setCreateAppVersion(String str) {
        this.createAppVersion = str;
    }

    public final void setCreationId(String str) {
        this.creationId = str;
    }

    public final void setCurrentZoomValue(Float f) {
        this.currentZoomValue = f;
    }

    public final void setDisableAddThumbnail(Boolean bool) {
        this.disableAddThumbnail = bool;
    }

    public final void setDraftType(int i) {
        this.draftType = i;
    }

    public final void setEditPageBottomButtonStyle(int i) {
        this.editPageBottomButtonStyle = i;
    }

    public final void setEnableMusicSync(Boolean bool) {
        this.enableMusicSync = bool;
    }

    public final void setEnableOptimizedRatioMask(int i) {
        this.enableOptimizedRatioMask = i;
    }

    public final void setFromComposer(Boolean bool) {
        this.isFromComposer = bool;
    }

    public final void setLastGidId(String str) {
        this.lastGidId = str;
    }

    public final void setLastGroupId(String str) {
        this.lastGroupId = str;
    }

    public final void setMaxDuration(double d) {
        this.maxDuration = d;
    }

    public final void setMultiImagesAutoPlay(Boolean bool) {
        this.isMultiImagesAutoPlay = bool;
    }

    public final void setMusicOriginMutuallyExclusive(boolean z) {
        this.musicOriginMutuallyExclusive = z;
    }

    public final void setMusicSyncMode(Boolean bool) {
        this.musicSyncMode = bool;
    }

    public final void setNeedSaveDraft(Boolean bool) {
        this.needSaveDraft = bool;
    }

    public final void setNeedShowChooseMusicScene(Boolean bool) {
        this.needShowChooseMusicScene = bool;
    }

    public final void setOpenMusicBeats(Boolean bool) {
        this.openMusicBeats = bool;
    }

    public final void setOriginAvatarUri(String str) {
        this.originAvatarUri = str;
    }

    public final void setOriginal(int i) {
        this.original = i;
    }

    public final void setOriginalGidDistance(Integer num) {
        this.originalGidDistance = num;
    }

    public final void setOriginalGroupId(String str) {
        this.originalGroupId = str;
    }

    public final void setPhotoMvMode(boolean z) {
        this.isPhotoMvMode = z;
    }

    public final void setPublishExtractCoverNeedUsVe(Boolean bool) {
        this.isPublishExtractCoverNeedUsVe = bool;
    }

    public final void setPublishState(int i) {
        this.publishState = i;
    }

    public final void setRecordMode(int i) {
        this.recordMode = i;
    }

    public final void setRecordOrientationType(Integer num) {
        this.recordOrientationType = num;
    }

    public final void setShootMode(int i) {
        this.shootMode = i;
    }

    public final void setSingleTemplate(int i) {
        this.isSingleTemplate = i;
    }

    public final void setSkipEditExtractCover(boolean z) {
        this.isSkipEditExtractCover = z;
    }

    public final void setStoryVideoRecordMode(boolean z) {
        this.isStoryVideoRecordMode = z;
    }

    public final void setTrackerDeviceOrientationType(Integer num) {
        this.trackerDeviceOrientationType = num;
    }

    public final void setVideoComposerCreation(boolean z) {
        this.isVideoComposerCreation = z;
    }

    public final void setVideoLengthMode(int i) {
        this.videoLengthMode = i;
    }

    public final void setVideoRecordToEditframeOptimized(int i) {
        this.isVideoRecordToEditframeOptimized = i;
    }

    public final void setVideoType(int i) {
        this.videoType = i;
    }

    public final void setPhotoCountDownMobParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.photoCountDownMobParams = map;
    }

    public ContextModel(String str, String str2, int i, int i2, double d, int i3, boolean z, int i4, boolean z2, boolean z3, int i5, int i6, int i7, int i8, String str3, String str4, String str5, Integer num, boolean z4, Float f, Boolean bool, Boolean bool2, String str6, int i9, int i10, boolean z5, int i11, String str7, Boolean bool3, int i12, Boolean bool4, boolean z6, Boolean bool5, Boolean bool6, int i13, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Integer num2, Integer num3, Map<String, String> photoCountDownMobParams, boolean z7) {
        Intrinsics.checkNotNullParameter(photoCountDownMobParams, "photoCountDownMobParams");
        this.createAppVersion = str;
        this.creationId = str2;
        this.original = i;
        this.activityVideoType = i2;
        this.maxDuration = d;
        this.videoLengthMode = i3;
        this.isStoryVideoRecordMode = z;
        this.draftType = i4;
        this.isClassicMvMode = z2;
        this.isPhotoMvMode = z3;
        this.videoType = i5;
        this.shootMode = i6;
        this.recordMode = i7;
        this.isSingleTemplate = i8;
        this.lastGidId = str3;
        this.lastGroupId = str4;
        this.originalGroupId = str5;
        this.originalGidDistance = num;
        this.containbackgroundvideo = z4;
        this.currentZoomValue = f;
        this.enableMusicSync = bool;
        this.musicSyncMode = bool2;
        this.originAvatarUri = str6;
        this.isVideoRecordToEditframeOptimized = i9;
        this.publishState = i10;
        this.isVideoComposerCreation = z5;
        this.editPageBottomButtonStyle = i11;
        this.activityTaskToken = str7;
        this.needSaveDraft = bool3;
        this.continueEditScene = i12;
        this.appliedPropAutoSticker = bool4;
        this.isSkipEditExtractCover = z6;
        this.isFromComposer = bool5;
        this.needShowChooseMusicScene = bool6;
        this.enableOptimizedRatioMask = i13;
        this.isPublishExtractCoverNeedUsVe = bool7;
        this.disableAddThumbnail = bool8;
        this.openMusicBeats = bool9;
        this.isMultiImagesAutoPlay = bool10;
        this.recordOrientationType = num2;
        this.trackerDeviceOrientationType = num3;
        this.photoCountDownMobParams = photoCountDownMobParams;
        this.musicOriginMutuallyExclusive = z7;
    }
}
