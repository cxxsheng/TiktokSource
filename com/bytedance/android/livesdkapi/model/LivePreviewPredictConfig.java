package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.List;
import java.util.Map;

/* loaded from: classes16.dex */
public final class LivePreviewPredictConfig {

    @SerializedName("ab_params")
    public Map<String, ? extends Object> abParams;

    @SerializedName("compare_thresholds")
    public List<Integer> compareThresholds;

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("show_toast_enable")
    public boolean showToastEnable;

    @SerializedName("sync_enable")
    public boolean syncEnable = true;

    @SerializedName("max_execute_duration")
    public long maxExecuteDuration = PageSessionHandleDelay.DEFAULT;

    public final Map<String, Object> getAbParams() {
        return this.abParams;
    }

    public final List<Integer> getCompareThresholds() {
        return this.compareThresholds;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final long getMaxExecuteDuration() {
        return this.maxExecuteDuration;
    }

    public final boolean getShowToastEnable() {
        return this.showToastEnable;
    }

    public final boolean getSyncEnable() {
        return this.syncEnable;
    }

    public final void setAbParams(Map<String, ? extends Object> map) {
        this.abParams = map;
    }

    public final void setCompareThresholds(List<Integer> list) {
        this.compareThresholds = list;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setMaxExecuteDuration(long j) {
        this.maxExecuteDuration = j;
    }

    public final void setShowToastEnable(boolean z) {
        this.showToastEnable = z;
    }

    public final void setSyncEnable(boolean z) {
        this.syncEnable = z;
    }
}
