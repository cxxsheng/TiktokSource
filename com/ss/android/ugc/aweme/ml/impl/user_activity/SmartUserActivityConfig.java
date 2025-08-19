package com.ss.android.ugc.aweme.ml.impl.user_activity;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes36.dex */
public final class SmartUserActivityConfig extends SmartSceneConfig {

    @SerializedName("activity_path_listen_mode")
    public int activityPathListenMode;

    @SerializedName("block_scene_list")
    public List<String> blockSceneList;

    @SerializedName("enable_build_path_feature")
    public boolean enableBuildPathFeature;

    @SerializedName("feed_scene_list")
    public List<String> feedSceneList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_home", "homepage_hot_container", "homepage_follow", "homepage_familiar", "homepage_nearby", "homepage_pad_hot"});

    @SerializedName("session_feature_range")
    public int sessionFeatureRange = 5;

    @SerializedName("day_feature_range")
    public int dayFeatureRange = 5;

    @SerializedName("threshold_list")
    public List<Float> thresholdList = CollectionsKt__CollectionsKt.emptyList();

    public final int getActivityPathListenMode() {
        return this.activityPathListenMode;
    }

    public final List<String> getBlockSceneList() {
        return this.blockSceneList;
    }

    public final int getDayFeatureRange() {
        return this.dayFeatureRange;
    }

    public final boolean getEnableBuildPathFeature() {
        return this.enableBuildPathFeature;
    }

    public final List<String> getFeedSceneList() {
        return this.feedSceneList;
    }

    public final int getSessionFeatureRange() {
        return this.sessionFeatureRange;
    }

    public final List<Float> getThresholdList() {
        return this.thresholdList;
    }

    public final void setActivityPathListenMode(int i) {
        this.activityPathListenMode = i;
    }

    public final void setBlockSceneList(List<String> list) {
        this.blockSceneList = list;
    }

    public final void setDayFeatureRange(int i) {
        this.dayFeatureRange = i;
    }

    public final void setEnableBuildPathFeature(boolean z) {
        this.enableBuildPathFeature = z;
    }

    public final void setFeedSceneList(List<String> list) {
        this.feedSceneList = list;
    }

    public final void setSessionFeatureRange(int i) {
        this.sessionFeatureRange = i;
    }

    public final void setThresholdList(List<Float> list) {
        this.thresholdList = list;
    }
}
