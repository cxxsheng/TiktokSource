package com.ss.android.ugc.aweme.aggregation.mix.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes28.dex */
public final class MultiSectionConfig implements Serializable {

    @SerializedName("progress_display_count")
    public int progressDisplayCount = 8;

    @SerializedName("trigger_preload_count")
    public int triggerPreloadCount = 3;

    @SerializedName("preload_max_count")
    public int preloadMaxCount = 8;

    public final int getPreloadMaxCount() {
        return this.preloadMaxCount;
    }

    public final int getProgressDisplayCount() {
        return this.progressDisplayCount;
    }

    public final int getTriggerPreloadCount() {
        return this.triggerPreloadCount;
    }

    public final void setPreloadMaxCount(int i) {
        this.preloadMaxCount = i;
    }

    public final void setProgressDisplayCount(int i) {
        this.progressDisplayCount = i;
    }

    public final void setTriggerPreloadCount(int i) {
        this.triggerPreloadCount = i;
    }
}
