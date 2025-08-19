package com.ss.android.ugc.aweme.ml.impl.show_time_strategy;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;

/* loaded from: classes36.dex */
public class SmartShowTimeStrategyConfig extends SmartSceneConfig {

    @SerializedName("inner_sample_interval")
    public long innerSampleInterval;

    @SerializedName("need_auto_callback")
    public boolean needAutoCallback;

    @SerializedName("sample_interval")
    public long sampleInterval;

    @SerializedName("trigger_event_type")
    public List<String> triggerEventType;

    @SerializedName("trigger_mode")
    public int triggerMode;

    @SerializedName("use_history_info")
    public boolean useHistoryInfo;

    public final long getInnerSampleInterval() {
        return this.innerSampleInterval;
    }

    public final boolean getNeedAutoCallback() {
        return this.needAutoCallback;
    }

    public final long getSampleInterval() {
        return this.sampleInterval;
    }

    public final List<String> getTriggerEventType() {
        return this.triggerEventType;
    }

    public final int getTriggerMode() {
        return this.triggerMode;
    }

    public final boolean getUseHistoryInfo() {
        return this.useHistoryInfo;
    }

    public SmartShowTimeStrategyConfig() {
        setScene("smart_show_time_strategy");
        this.outType = "classify";
        this.runTimeGap = 5000L;
        this.nextRealCnt = 5;
    }

    public final void setInnerSampleInterval(long j) {
        this.innerSampleInterval = j;
    }

    public final void setNeedAutoCallback(boolean z) {
        this.needAutoCallback = z;
    }

    public final void setSampleInterval(long j) {
        this.sampleInterval = j;
    }

    public final void setTriggerEventType(List<String> list) {
        this.triggerEventType = list;
    }

    public final void setTriggerMode(int i) {
        this.triggerMode = i;
    }

    public final void setUseHistoryInfo(boolean z) {
        this.useHistoryInfo = z;
    }
}
