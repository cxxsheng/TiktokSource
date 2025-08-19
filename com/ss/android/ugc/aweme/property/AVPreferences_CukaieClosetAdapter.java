package com.ss.android.ugc.aweme.property;

import X.C1I0N;
import X.C1I0P;

/* loaded from: classes49.dex */
public final class AVPreferences_CukaieClosetAdapter extends C1I0P implements AVPreferences {
    public AVPreferences_CukaieClosetAdapter(C1I0N c1i0n) {
        super(c1i0n);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public int getBackCameraFilter(int i) {
        return getStore().getInt("back_camera_filter", i);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public int getBeautificationMode(int i) {
        return getStore().getInt("beautification_mode", i);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public boolean getBeautyClearFemaleRecognize(boolean z) {
        return getStore().getBoolean("beauty_clear_female_recognize", z);
    }

    public boolean getBeautyGenderRecognition(boolean z) {
        return getStore().getBoolean("beauty_gender_recognition", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public boolean getBubbleGuideShown(boolean z) {
        return getStore().getBoolean("setting_bubble_guide_shown", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public int getCameraNumbers(int i) {
        return getStore().getInt("camera_numbers", i);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public int getCameraPosition(int i) {
        return getStore().getInt("camera_position", i);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public boolean getContourModelCopied(boolean z) {
        return getStore().getBoolean("contour_mode_copied", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public boolean getDisableFilter(boolean z) {
        return getStore().getBoolean("disable_filter", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public boolean getDurationMode(boolean z) {
        return getStore().getBoolean("duration_mode", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public int getEffectResourceVersion(int i) {
        return getStore().getInt("effect_resource_version", i);
    }

    public boolean getEffectShareCopied(boolean z) {
        return getStore().getBoolean("effect_share_copied", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public boolean getEnablePreUpload(boolean z) {
        return getStore().getBoolean("enable_pre_upload", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public boolean getEnablePreUploadByUser(boolean z) {
        return getStore().getBoolean("enable_pre_upload_by_user", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public int getFrontCameraFilter(int i) {
        return getStore().getInt("front_camera_filter", i);
    }

    public boolean getLoadOldUserLevel(boolean z) {
        return getStore().getBoolean("load_old_user_level", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public float getMaleProbThreshold(float f) {
        return getStore().getFloat("male_prob_threshold", f);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public int getPreUploadEncryptionMode(int i) {
        return getStore().getInt("pre_upload_encryption_mode", i);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public boolean getPublishPermissionDialogFriend(boolean z) {
        return getStore().getBoolean("publish_permission_dialog_friend", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public boolean getPublishPermissionDialogPrivate(boolean z) {
        return getStore().getBoolean("publish_permission_dialog_private", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public int getReactDuetSettingCurrent(int i) {
        return getStore().getInt("react_duet_setting", i);
    }

    public boolean getReactionTipShow(boolean z) {
        return getStore().getBoolean("reaction_tip_show", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public int getRecordUseSuccessCameraType(int i) {
        return getStore().getInt("record_use_success_camera_type", i);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public int getRecordUseSuccessRecordProfile(int i) {
        return getStore().getInt("record_use_success_hardware_profile", i);
    }

    public boolean getReshapeModelCopied(boolean z) {
        return getStore().getBoolean("reshape_mode_copied", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public String getSdkV4AuthKey(String str) {
        return getStore().getString("sdk_v4_auth_key", str);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public boolean getSpeedPanelOpen(boolean z) {
        return getStore().getBoolean("speed_panel_open", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public boolean getStorageMonitorLocalSwitch(boolean z) {
        return getStore().getBoolean("storage_monitor_local_switch", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public String getStorySdkV4AuthKey(String str) {
        return getStore().getString("story_sdk_v4_auth_key", str);
    }

    public boolean getUlikeBeautyCopied(boolean z) {
        return getStore().getBoolean("ulike_beauty_model_copied", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public int getUserBigEyeLevel(int i) {
        return getStore().getInt("user_big_eye_level", i);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public int getUserBlushLevel(int i) {
        return getStore().getInt("user_blush_level", i);
    }

    public boolean getUserChangeBigEyeLevel(boolean z) {
        return getStore().getBoolean("user_change_big_eye_level", z);
    }

    public boolean getUserChangeBlushLevel(boolean z) {
        return getStore().getBoolean("user_change_blush_level", z);
    }

    public boolean getUserChangeLipLevel(boolean z) {
        return getStore().getBoolean("user_change_lip_level", z);
    }

    public boolean getUserChangeShapeLevel(boolean z) {
        return getStore().getBoolean("user_change_shape_level", z);
    }

    public boolean getUserChangeSkinLevel(boolean z) {
        return getStore().getBoolean("user_change_smooth_skin_level", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public int getUserLipLevel(int i) {
        return getStore().getInt("user_lip_level", i);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public int getUserShapeLevel(int i) {
        return getStore().getInt("user_shape_level", i);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public int getUserSmoothSkinLevel(int i) {
        return getStore().getInt("user_smooth_skin_level", i);
    }

    public int getUserUlikeBigEyeLevel(int i) {
        return getStore().getInt("user_ulike_big_eye_level", i);
    }

    public int getUserUlikeBlushLevel(int i) {
        return getStore().getInt("user_ulike_blush_level", i);
    }

    public int getUserUlikeLipLevel(int i) {
        return getStore().getInt("user_ulike_lip_level", i);
    }

    public int getUserUlikeShapeLevel(int i) {
        return getStore().getInt("user_ulike_shape_level", i);
    }

    public int getUserUlikeSmoothSkinLevel(int i) {
        return getStore().getInt("user_ulike_smooth_skin_level", i);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public boolean getWatermarkHardcode(boolean z) {
        return getStore().getBoolean("use_watermark_hardcode", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setBackCameraFilter(int i) {
        getStore().saveInt("back_camera_filter", i);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setBeautificationMode(int i) {
        getStore().saveInt("beautification_mode", i);
    }

    public void setBeautyClearFemaleRecognize(boolean z) {
        getStore().saveBoolean("beauty_clear_female_recognize", z);
    }

    public void setBeautyGenderRecognition(boolean z) {
        getStore().saveBoolean("beauty_gender_recognition", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setBubbleGuideShown(boolean z) {
        getStore().saveBoolean("setting_bubble_guide_shown", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setCameraNumbers(int i) {
        getStore().saveInt("camera_numbers", i);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setCameraPosition(int i) {
        getStore().saveInt("camera_position", i);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setContourModelCopied(boolean z) {
        getStore().saveBoolean("contour_mode_copied", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setDisableFilter(boolean z) {
        getStore().saveBoolean("disable_filter", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setDurationMode(boolean z) {
        getStore().saveBoolean("duration_mode", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setEffectResourceVersion(int i) {
        getStore().saveInt("effect_resource_version", i);
    }

    public void setEffectShareCopied(boolean z) {
        getStore().saveBoolean("effect_share_copied", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setEnablePreUpload(boolean z) {
        getStore().saveBoolean("enable_pre_upload", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setEnablePreUploadByUser(boolean z) {
        getStore().saveBoolean("enable_pre_upload_by_user", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setFrontCameraFilter(int i) {
        getStore().saveInt("front_camera_filter", i);
    }

    public void setLoadOldUserLevel(boolean z) {
        getStore().saveBoolean("load_old_user_level", z);
    }

    public void setMaleProbThreshold(float f) {
        getStore().saveFloat("male_prob_threshold", f);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setPreUploadEncryptionMode(int i) {
        getStore().saveInt("pre_upload_encryption_mode", i);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setPublishPermissionDialogFriend(boolean z) {
        getStore().saveBoolean("publish_permission_dialog_friend", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setPublishPermissionDialogPrivate(boolean z) {
        getStore().saveBoolean("publish_permission_dialog_private", z);
    }

    public void setReactDuetSettingCurrent(int i) {
        getStore().saveInt("react_duet_setting", i);
    }

    public void setReactionTipShow(boolean z) {
        getStore().saveBoolean("reaction_tip_show", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setRecordUseSuccessCameraType(int i) {
        getStore().saveInt("record_use_success_camera_type", i);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setRecordUseSuccessRecordProfile(int i) {
        getStore().saveInt("record_use_success_hardware_profile", i);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setReshapeModelCopied(boolean z) {
        getStore().saveBoolean("reshape_mode_copied", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setSdkV4AuthKey(String str) {
        getStore().saveString("sdk_v4_auth_key", str);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setSpeedPanelOpen(boolean z) {
        getStore().saveBoolean("speed_panel_open", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setStorageMonitorLocalSwitch(boolean z) {
        getStore().saveBoolean("storage_monitor_local_switch", z);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setStorySdkV4AuthKey(String str) {
        getStore().saveString("story_sdk_v4_auth_key", str);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setUlikeBeautyCopied(boolean z) {
        getStore().saveBoolean("ulike_beauty_model_copied", z);
    }

    public void setUserBigEyeLevel(int i) {
        getStore().saveInt("user_big_eye_level", i);
    }

    public void setUserBlushLevel(int i) {
        getStore().saveInt("user_blush_level", i);
    }

    public void setUserChangeBigEyeLevel(boolean z) {
        getStore().saveBoolean("user_change_big_eye_level", z);
    }

    public void setUserChangeBlushLevel(boolean z) {
        getStore().saveBoolean("user_change_blush_level", z);
    }

    public void setUserChangeLipLevel(boolean z) {
        getStore().saveBoolean("user_change_lip_level", z);
    }

    public void setUserChangeShapeLevel(boolean z) {
        getStore().saveBoolean("user_change_shape_level", z);
    }

    public void setUserChangeSkinLevel(boolean z) {
        getStore().saveBoolean("user_change_smooth_skin_level", z);
    }

    public void setUserLipLevel(int i) {
        getStore().saveInt("user_lip_level", i);
    }

    public void setUserShapeLevel(int i) {
        getStore().saveInt("user_shape_level", i);
    }

    public void setUserSmoothSkinLevel(int i) {
        getStore().saveInt("user_smooth_skin_level", i);
    }

    public void setUserUlikeBigEyeLevel(int i) {
        getStore().saveInt("user_ulike_big_eye_level", i);
    }

    public void setUserUlikeBlushLevel(int i) {
        getStore().saveInt("user_ulike_blush_level", i);
    }

    public void setUserUlikeLipLevel(int i) {
        getStore().saveInt("user_ulike_lip_level", i);
    }

    public void setUserUlikeShapeLevel(int i) {
        getStore().saveInt("user_ulike_shape_level", i);
    }

    public void setUserUlikeSmoothSkinLevel(int i) {
        getStore().saveInt("user_ulike_smooth_skin_level", i);
    }

    @Override // com.ss.android.ugc.aweme.property.AVPreferences
    public void setWatermarkHardcode(boolean z) {
        getStore().saveBoolean("use_watermark_hardcode", z);
    }
}
