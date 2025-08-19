package com.ss.android.ugc.aweme.property;

import com.bytedance.cukaie.closet.annotation.Closet;
import com.bytedance.cukaie.closet.annotation.In;
import com.bytedance.cukaie.closet.annotation.Out;

@Closet("av_settings.xml")
/* loaded from: classes49.dex */
public interface AVPreferences {
    @Out("back_camera_filter")
    int getBackCameraFilter(int i);

    @Out("beautification_mode")
    int getBeautificationMode(int i);

    @Out("beauty_clear_female_recognize")
    boolean getBeautyClearFemaleRecognize(boolean z);

    @Out("setting_bubble_guide_shown")
    boolean getBubbleGuideShown(boolean z);

    @In("camera_numbers")
    int getCameraNumbers(int i);

    @Out("camera_position")
    int getCameraPosition(int i);

    @Out("contour_mode_copied")
    boolean getContourModelCopied(boolean z);

    @Out("disable_filter")
    boolean getDisableFilter(boolean z);

    @Out("duration_mode")
    boolean getDurationMode(boolean z);

    @Out("effect_resource_version")
    int getEffectResourceVersion(int i);

    @Out("enable_pre_upload")
    boolean getEnablePreUpload(boolean z);

    @Out("enable_pre_upload_by_user")
    boolean getEnablePreUploadByUser(boolean z);

    @Out("front_camera_filter")
    int getFrontCameraFilter(int i);

    @Out("male_prob_threshold")
    float getMaleProbThreshold(float f);

    @Out("pre_upload_encryption_mode")
    int getPreUploadEncryptionMode(int i);

    @Out("publish_permission_dialog_friend")
    boolean getPublishPermissionDialogFriend(boolean z);

    @Out("publish_permission_dialog_private")
    boolean getPublishPermissionDialogPrivate(boolean z);

    @Out("react_duet_setting")
    int getReactDuetSettingCurrent(int i);

    @Out("record_use_success_camera_type")
    int getRecordUseSuccessCameraType(int i);

    @Out("record_use_success_hardware_profile")
    int getRecordUseSuccessRecordProfile(int i);

    @Out("sdk_v4_auth_key")
    String getSdkV4AuthKey(String str);

    @Out("speed_panel_open")
    boolean getSpeedPanelOpen(boolean z);

    @Out("storage_monitor_local_switch")
    boolean getStorageMonitorLocalSwitch(boolean z);

    @Out("story_sdk_v4_auth_key")
    String getStorySdkV4AuthKey(String str);

    @Out("user_big_eye_level")
    int getUserBigEyeLevel(int i);

    @Out("user_blush_level")
    int getUserBlushLevel(int i);

    @Out("user_lip_level")
    int getUserLipLevel(int i);

    @Out("user_shape_level")
    int getUserShapeLevel(int i);

    @Out("user_smooth_skin_level")
    int getUserSmoothSkinLevel(int i);

    @Out("use_watermark_hardcode")
    boolean getWatermarkHardcode(boolean z);

    @In("back_camera_filter")
    void setBackCameraFilter(int i);

    @In("beautification_mode")
    void setBeautificationMode(int i);

    @In("setting_bubble_guide_shown")
    void setBubbleGuideShown(boolean z);

    @In("camera_numbers")
    void setCameraNumbers(int i);

    @In("camera_position")
    void setCameraPosition(int i);

    @In("contour_mode_copied")
    void setContourModelCopied(boolean z);

    @In("disable_filter")
    void setDisableFilter(boolean z);

    @In("duration_mode")
    void setDurationMode(boolean z);

    @In("effect_resource_version")
    void setEffectResourceVersion(int i);

    @In("enable_pre_upload")
    void setEnablePreUpload(boolean z);

    @In("enable_pre_upload_by_user")
    void setEnablePreUploadByUser(boolean z);

    @In("front_camera_filter")
    void setFrontCameraFilter(int i);

    @In("pre_upload_encryption_mode")
    void setPreUploadEncryptionMode(int i);

    @In("publish_permission_dialog_friend")
    void setPublishPermissionDialogFriend(boolean z);

    @In("publish_permission_dialog_private")
    void setPublishPermissionDialogPrivate(boolean z);

    @In("record_use_success_camera_type")
    void setRecordUseSuccessCameraType(int i);

    @In("record_use_success_hardware_profile")
    void setRecordUseSuccessRecordProfile(int i);

    @In("reshape_mode_copied")
    void setReshapeModelCopied(boolean z);

    @In("sdk_v4_auth_key")
    void setSdkV4AuthKey(String str);

    @In("speed_panel_open")
    void setSpeedPanelOpen(boolean z);

    @In("storage_monitor_local_switch")
    void setStorageMonitorLocalSwitch(boolean z);

    @In("story_sdk_v4_auth_key")
    void setStorySdkV4AuthKey(String str);

    @In("ulike_beauty_model_copied")
    void setUlikeBeautyCopied(boolean z);

    @In("use_watermark_hardcode")
    void setWatermarkHardcode(boolean z);
}
