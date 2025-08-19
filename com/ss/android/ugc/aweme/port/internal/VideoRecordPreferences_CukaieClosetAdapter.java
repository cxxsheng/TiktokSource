package com.ss.android.ugc.aweme.port.internal;

import X.C1I0N;
import X.C1I0P;

/* loaded from: classes49.dex */
public final class VideoRecordPreferences_CukaieClosetAdapter extends C1I0P implements VideoRecordPreferences {
    public int getResourcesVersion() {
        return getStore().getInt("resources_version", 0);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences
    public String getUploadRecoverPath() {
        return getStore().getString("uploadRecoverPath", "");
    }

    public VideoRecordPreferences_CukaieClosetAdapter(C1I0N c1i0n) {
        super(c1i0n);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences
    public int getCountDownMode(int i) {
        return getStore().getInt("count_down_mode", i);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences
    public int getHDRFilterModelVersion(int i) {
        return getStore().getInt("hdr_resource_model_version", i);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences
    public long getLastCleanDraftCacheTime(long j) {
        return getStore().getLong("Last_clean_draft_cache_Time", j);
    }

    public int getLastMicState(int i) {
        return getStore().getInt("record_last_mic_state", i);
    }

    public long getMainPlusClickedTime(long j) {
        return getStore().getLong("main_plus_clicked_time", j);
    }

    public long getMainPlusShowBubbleTime(long j) {
        return getStore().getLong("main_plus_show_bubble_time", j);
    }

    public String getRecordDraftStayExitTimes(String str) {
        return getStore().getString("record_draft_stay_exit_times", str);
    }

    public long getRecordDraftStayShowCurTime(long j) {
        return getStore().getLong("record_draft_stay_show_cur_time", j);
    }

    public String getRecordDraftStayShowList(String str) {
        return getStore().getString("record_draft_stay_show_list", str);
    }

    public float getUlikeBeautyBlushDefault(float f) {
        return getStore().getFloat("ulikebeauty_blush_default", f);
    }

    public float getUlikeBeautyBlushMax(float f) {
        return getStore().getFloat("ulikebeauty_blush_max", f);
    }

    public String getUlikeBeautyDownloadData(String str) {
        return getStore().getString("ulikebeauty_download_data", str);
    }

    public float getUlikeBeautyEyeMax(float f) {
        return getStore().getFloat("ulikebeauty_eye_max", f);
    }

    public float getUlikeBeautyLipDefault(float f) {
        return getStore().getFloat("ulikebeauty_lip_default", f);
    }

    public float getUlikeBeautyLipMax(float f) {
        return getStore().getFloat("ulikebeauty_lip_max", f);
    }

    public float getUlikeBeautyShapeDefault(float f) {
        return getStore().getFloat("ulikebeauty_shape_default", f);
    }

    public float getUlikeBeautyShapeMax(float f) {
        return getStore().getFloat("ulikebeauty_shape_max", f);
    }

    public float getUlikeBeautySharpDefault(float f) {
        return getStore().getFloat("ulikebeauty_sharp_default", f);
    }

    public float getUlikeBeautySharpMax(float f) {
        return getStore().getFloat("ulikebeauty_sharp_max", f);
    }

    public float getUlikeBeautySmoothDefault(float f) {
        return getStore().getFloat("ulikebeauty_smooth_default", f);
    }

    public float getUlikeBeautySmoothMax(float f) {
        return getStore().getFloat("ulikebeauty_smooth_max", f);
    }

    public float getUlikeEyeDefault(float f) {
        return getStore().getFloat("ulikebeauty_eye_default", f);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences
    public long getZTLastInsertTime(long j) {
        return getStore().getLong("ZT_Last_Insert_Time", j);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences
    public boolean isBlessingTagClicked(boolean z) {
        return getStore().getBoolean("has_click_blessing_tag", z);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences
    public boolean isDurationModeManuallyChange(boolean z) {
        return getStore().getBoolean("is_duration_mode_manually_change", z);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences
    public boolean isFirstEnterRecordPage(boolean z) {
        return getStore().getBoolean("is_first_enter_record_page", z);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences
    public void setBlessingTagClicked(boolean z) {
        getStore().saveBoolean("has_click_blessing_tag", z);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences
    public void setCountDownMode(int i) {
        getStore().saveInt("count_down_mode", i);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences
    public void setDurationModeManuallyChange(boolean z) {
        getStore().saveBoolean("is_duration_mode_manually_change", z);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences
    public void setFirstEnterRecordPage(boolean z) {
        getStore().saveBoolean("is_first_enter_record_page", z);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences
    public void setHDRFilterModelVersion(int i) {
        getStore().saveInt("hdr_resource_model_version", i);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences
    public void setLastCleanDraftCacheTime(long j) {
        getStore().saveLong("Last_clean_draft_cache_Time", j);
    }

    public void setLastMicState(int i) {
        getStore().saveInt("record_last_mic_state", i);
    }

    public void setMainPlusClickedTime(long j) {
        getStore().saveLong("main_plus_clicked_time", j);
    }

    public void setMainPlusHasShowBubble(long j) {
        getStore().saveLong("main_plus_show_bubble_time", j);
    }

    public void setRecordDraftStayExitTimes(String str) {
        getStore().saveString("record_draft_stay_exit_times", str);
    }

    public void setRecordDraftStayShowCurTime(long j) {
        getStore().saveLong("record_draft_stay_show_cur_time", j);
    }

    public void setRecordDraftStayShowList(String str) {
        getStore().saveString("record_draft_stay_show_list", str);
    }

    public void setResourcesVersion(int i) {
        getStore().saveInt("resources_version", i);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences
    public void setShouldShowCountDownNewTag(boolean z) {
        getStore().saveBoolean("count_down_new_tag", z);
    }

    public void setUlikeBeautyBlushDefault(float f) {
        getStore().saveFloat("ulikebeauty_blush_default", f);
    }

    public void setUlikeBeautyBlushMax(float f) {
        getStore().saveFloat("ulikebeauty_blush_max", f);
    }

    public void setUlikeBeautyDownloadData(String str) {
        getStore().saveString("ulikebeauty_download_data", str);
    }

    public void setUlikeBeautyEyeDefault(float f) {
        getStore().saveFloat("ulikebeauty_eye_default", f);
    }

    public void setUlikeBeautyEyeMax(float f) {
        getStore().saveFloat("ulikebeauty_eye_max", f);
    }

    public void setUlikeBeautyLipDefault(float f) {
        getStore().saveFloat("ulikebeauty_lip_default", f);
    }

    public void setUlikeBeautyLipMax(float f) {
        getStore().saveFloat("ulikebeauty_lip_max", f);
    }

    public void setUlikeBeautyShapeDefault(float f) {
        getStore().saveFloat("ulikebeauty_shape_default", f);
    }

    public void setUlikeBeautyShapeMax(float f) {
        getStore().saveFloat("ulikebeauty_shape_max", f);
    }

    public void setUlikeBeautySharpDefault(float f) {
        getStore().saveFloat("ulikebeauty_sharp_default", f);
    }

    public void setUlikeBeautySharpMax(float f) {
        getStore().saveFloat("ulikebeauty_sharp_max", f);
    }

    public void setUlikeBeautySmoothDefault(float f) {
        getStore().saveFloat("ulikebeauty_smooth_default", f);
    }

    public void setUlikeBeautySmoothMax(float f) {
        getStore().saveFloat("ulikebeauty_smooth_max", f);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences
    public void setUploadRecoverPath(String str) {
        getStore().saveString("uploadRecoverPath", str);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences
    public void setZTLastInsertTime(long j) {
        getStore().saveLong("ZT_Last_Insert_Time", j);
    }

    public boolean shouldShowCountDownNewTag(boolean z) {
        return getStore().getBoolean("count_down_new_tag", z);
    }
}
