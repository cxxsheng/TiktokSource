package com.ss.android.ugc.aweme.ml.impl.art_score;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;

/* loaded from: classes36.dex */
public final class SmartArtScoreConfigV2 extends SmartSceneConfig {

    @SerializedName("memory_level_filter")
    public List<String> memoryLevelFilter;

    @SerializedName("need_scene_info")
    public boolean needSceneInfo;

    @SerializedName("trigger_gap")
    public long triggerGap;

    @SerializedName("trigger_scene_list")
    public List<String> triggerSceneList;

    @SerializedName("trigger_tab_list")
    public List<String> triggerTabList;

    public final List<String> getMemoryLevelFilter() {
        return this.memoryLevelFilter;
    }

    public final boolean getNeedSceneInfo() {
        return this.needSceneInfo;
    }

    public final long getTriggerGap() {
        return this.triggerGap;
    }

    public final List<String> getTriggerSceneList() {
        return this.triggerSceneList;
    }

    public final List<String> getTriggerTabList() {
        return this.triggerTabList;
    }

    public SmartArtScoreConfigV2() {
        setScene("smart_art_score_service_v2");
        this.outType = "classify";
        this.triggerGap = 30000L;
    }

    public final void setMemoryLevelFilter(List<String> list) {
        this.memoryLevelFilter = list;
    }

    public final void setNeedSceneInfo(boolean z) {
        this.needSceneInfo = z;
    }

    public final void setTriggerGap(long j) {
        this.triggerGap = j;
    }

    public final void setTriggerSceneList(List<String> list) {
        this.triggerSceneList = list;
    }

    public final void setTriggerTabList(List<String> list) {
        this.triggerTabList = list;
    }
}
