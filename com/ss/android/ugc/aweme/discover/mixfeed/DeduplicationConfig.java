package com.ss.android.ugc.aweme.discover.mixfeed;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class DeduplicationConfig implements Serializable {

    @SerializedName("deduplication_targets")
    public List<Integer> deduplicationTargets;

    @SerializedName("detail_trigger_time")
    public int detailTriggerTime;

    @SerializedName("result_trigger_time")
    public int resultTriggerTime;

    public final List<Integer> getDeduplicationTargets() {
        return this.deduplicationTargets;
    }

    public final int getDetailTriggerTime() {
        return this.detailTriggerTime;
    }

    public final int getResultTriggerTime() {
        return this.resultTriggerTime;
    }

    public final void setDeduplicationTargets(List<Integer> list) {
        this.deduplicationTargets = list;
    }

    public final void setDetailTriggerTime(int i) {
        this.detailTriggerTime = i;
    }

    public final void setResultTriggerTime(int i) {
        this.resultTriggerTime = i;
    }
}
