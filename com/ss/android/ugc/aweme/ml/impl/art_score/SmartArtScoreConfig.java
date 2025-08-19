package com.ss.android.ugc.aweme.ml.impl.art_score;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;

/* loaded from: classes36.dex */
public final class SmartArtScoreConfig extends SmartSceneConfig {

    @SerializedName("sample_interval")
    public long sampleInterval;

    @SerializedName("trigger_by_default")
    public boolean triggerByDefault;

    @SerializedName("trigger_event_type")
    public List<String> triggerEventType;

    @SerializedName("trigger_mode")
    public int triggerMode;

    public final long getSampleInterval() {
        return this.sampleInterval;
    }

    public final boolean getTriggerByDefault() {
        return this.triggerByDefault;
    }

    public final List<String> getTriggerEventType() {
        return this.triggerEventType;
    }

    public final int getTriggerMode() {
        return this.triggerMode;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartArtScoreConfig() {
        setScene("smart_art_prf_score");
        this.outType = "classify";
        this.nextRealCnt = 5;
    }

    public final void setSampleInterval(long j) {
        this.sampleInterval = j;
    }

    public final void setTriggerByDefault(boolean z) {
        this.triggerByDefault = z;
    }

    public final void setTriggerEventType(List<String> list) {
        this.triggerEventType = list;
    }

    public final void setTriggerMode(int i) {
        this.triggerMode = i;
    }
}
