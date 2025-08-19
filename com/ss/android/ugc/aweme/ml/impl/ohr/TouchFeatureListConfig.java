package com.ss.android.ugc.aweme.ml.impl.ohr;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class TouchFeatureListConfig {

    @SerializedName("continuous_clicks_judge")
    public boolean continuousClicksJudge;

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_record_all_motion")
    public boolean enableRecordAllMotion;

    @SerializedName("max_size")
    public int maxSize = 15;

    @SerializedName("record_gap")
    public long recordGap = 5000;

    @SerializedName("ev_cnt_threshold")
    public int evCntThreshold = 1;

    @SerializedName("cc_cnt_threshold")
    public int ccCntThreshold = 2;

    @SerializedName("cc_size_threshold_x")
    public int ccSizeThresholdX = 30;

    @SerializedName("cc_size_threshold_y")
    public int ccSizeThresholdY = 30;

    @SerializedName("cc_time_gap_threshold")
    public long ccTimeGapThreshold = 1500;

    @SerializedName("cc_motion_cnt_threshold")
    public int ccMotionCntThreshold = 3;

    public final int getCcCntThreshold() {
        return this.ccCntThreshold;
    }

    public final int getCcMotionCntThreshold() {
        return this.ccMotionCntThreshold;
    }

    public final int getCcSizeThresholdX() {
        return this.ccSizeThresholdX;
    }

    public final int getCcSizeThresholdY() {
        return this.ccSizeThresholdY;
    }

    public final long getCcTimeGapThreshold() {
        return this.ccTimeGapThreshold;
    }

    public final boolean getContinuousClicksJudge() {
        return this.continuousClicksJudge;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableRecordAllMotion() {
        return this.enableRecordAllMotion;
    }

    public final int getEvCntThreshold() {
        return this.evCntThreshold;
    }

    public final int getMaxSize() {
        return this.maxSize;
    }

    public final long getRecordGap() {
        return this.recordGap;
    }

    public final void setCcCntThreshold(int i) {
        this.ccCntThreshold = i;
    }

    public final void setCcMotionCntThreshold(int i) {
        this.ccMotionCntThreshold = i;
    }

    public final void setCcSizeThresholdX(int i) {
        this.ccSizeThresholdX = i;
    }

    public final void setCcSizeThresholdY(int i) {
        this.ccSizeThresholdY = i;
    }

    public final void setCcTimeGapThreshold(long j) {
        this.ccTimeGapThreshold = j;
    }

    public final void setContinuousClicksJudge(boolean z) {
        this.continuousClicksJudge = z;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableRecordAllMotion(boolean z) {
        this.enableRecordAllMotion = z;
    }

    public final void setEvCntThreshold(int i) {
        this.evCntThreshold = i;
    }

    public final void setMaxSize(int i) {
        this.maxSize = i;
    }

    public final void setRecordGap(long j) {
        this.recordGap = j;
    }
}
