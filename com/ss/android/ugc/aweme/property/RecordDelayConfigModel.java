package com.ss.android.ugc.aweme.property;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes9.dex */
public final class RecordDelayConfigModel {

    @SerializedName("record_first_frame_delay")
    public int recordFirstFrameDelay = -1;

    @SerializedName("record_ui_first_frame_delay")
    public int recordUIFirstFrameDelay = -1;

    @SerializedName("effect_download_delay")
    public int effectDownloadDelay = -1;

    @SerializedName("effect_apply_delay")
    public int effectApplyDelay = -1;

    public final int getEffectApplyDelay() {
        return this.effectApplyDelay;
    }

    public final int getEffectDownloadDelay() {
        return this.effectDownloadDelay;
    }

    public final int getRecordFirstFrameDelay() {
        return this.recordFirstFrameDelay;
    }

    public final int getRecordUIFirstFrameDelay() {
        return this.recordUIFirstFrameDelay;
    }

    public final void setEffectApplyDelay(int i) {
        this.effectApplyDelay = i;
    }

    public final void setEffectDownloadDelay(int i) {
        this.effectDownloadDelay = i;
    }

    public final void setRecordFirstFrameDelay(int i) {
        this.recordFirstFrameDelay = i;
    }

    public final void setRecordUIFirstFrameDelay(int i) {
        this.recordUIFirstFrameDelay = i;
    }
}
