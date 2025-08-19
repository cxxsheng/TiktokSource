package com.ss.android.ugc.aweme.port.internal;

import com.bytedance.cukaie.closet.annotation.Closet;
import com.bytedance.cukaie.closet.annotation.In;
import com.bytedance.cukaie.closet.annotation.Out;

@Closet("VideoRecord")
/* loaded from: classes9.dex */
public interface VideoRecordPreferences {
    @Out("count_down_mode")
    int getCountDownMode(int i);

    @Out("hdr_resource_model_version")
    int getHDRFilterModelVersion(int i);

    @Out("Last_clean_draft_cache_Time")
    long getLastCleanDraftCacheTime(long j);

    @Out("uploadRecoverPath")
    String getUploadRecoverPath();

    @Out("ZT_Last_Insert_Time")
    long getZTLastInsertTime(long j);

    @Out("has_click_blessing_tag")
    boolean isBlessingTagClicked(boolean z);

    @Out("is_duration_mode_manually_change")
    boolean isDurationModeManuallyChange(boolean z);

    @Out("is_first_enter_record_page")
    boolean isFirstEnterRecordPage(boolean z);

    @In("has_click_blessing_tag")
    void setBlessingTagClicked(boolean z);

    @In("count_down_mode")
    void setCountDownMode(int i);

    @In("is_duration_mode_manually_change")
    void setDurationModeManuallyChange(boolean z);

    @In("is_first_enter_record_page")
    void setFirstEnterRecordPage(boolean z);

    @In("hdr_resource_model_version")
    void setHDRFilterModelVersion(int i);

    @In("Last_clean_draft_cache_Time")
    void setLastCleanDraftCacheTime(long j);

    @In("count_down_new_tag")
    void setShouldShowCountDownNewTag(boolean z);

    @In("uploadRecoverPath")
    void setUploadRecoverPath(String str);

    @In("ZT_Last_Insert_Time")
    void setZTLastInsertTime(long j);
}
