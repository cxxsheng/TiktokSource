package com.ss.android.ugc.aweme.ml.impl.user_activity;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes36.dex */
public final class IncentiveServiceConfig extends SmartSceneConfig {

    @SerializedName("memory_rate_control")
    public boolean memoryRateControl;

    @SerializedName("pythia_control")
    public boolean pythiaControl;

    @SerializedName("use_task_page_cnt")
    public boolean useTaskPageCnt = true;

    @SerializedName("enable_pitaya_listener")
    public boolean enablePitayaListener = true;

    @SerializedName("pitaya_feature_business")
    public String pitayaFeatureBusiness = "scene_change_feature_dylite";

    @SerializedName("feed_scene_list")
    public List<String> feedSceneList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_home", "homepage_hot_container", "homepage_follow", "homepage_familiar", "homepage_nearby", "homepage_pad_hot"});

    @SerializedName("memory_rate_control_threshold")
    public float memoryRateControlThreshold = 0.7f;

    @SerializedName("pythia_control_threshold")
    public float pythiaControlThreshold = 48.0f;

    public final boolean getEnablePitayaListener() {
        return this.enablePitayaListener;
    }

    public final List<String> getFeedSceneList() {
        return this.feedSceneList;
    }

    public final boolean getMemoryRateControl() {
        return this.memoryRateControl;
    }

    public final float getMemoryRateControlThreshold() {
        return this.memoryRateControlThreshold;
    }

    public final String getPitayaFeatureBusiness() {
        return this.pitayaFeatureBusiness;
    }

    public final boolean getPythiaControl() {
        return this.pythiaControl;
    }

    public final float getPythiaControlThreshold() {
        return this.pythiaControlThreshold;
    }

    public final boolean getUseTaskPageCnt() {
        return this.useTaskPageCnt;
    }

    public final void setEnablePitayaListener(boolean z) {
        this.enablePitayaListener = z;
    }

    public final void setFeedSceneList(List<String> list) {
        this.feedSceneList = list;
    }

    public final void setMemoryRateControl(boolean z) {
        this.memoryRateControl = z;
    }

    public final void setMemoryRateControlThreshold(float f) {
        this.memoryRateControlThreshold = f;
    }

    public final void setPitayaFeatureBusiness(String str) {
        this.pitayaFeatureBusiness = str;
    }

    public final void setPythiaControl(boolean z) {
        this.pythiaControl = z;
    }

    public final void setPythiaControlThreshold(float f) {
        this.pythiaControlThreshold = f;
    }

    public final void setUseTaskPageCnt(boolean z) {
        this.useTaskPageCnt = z;
    }
}
