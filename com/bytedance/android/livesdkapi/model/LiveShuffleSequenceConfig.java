package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes12.dex */
public final class LiveShuffleSequenceConfig {

    @SerializedName("disable_reset_feature_map")
    public boolean disableResetFeatureMap;

    @SerializedName("enable")
    public boolean enable = true;

    @SerializedName("live_preview_time_sum_fix_enable")
    public boolean enableFixLivePreviewTimeSum;

    @SerializedName("feature_manager_features_map")
    public Map<String, String> featureManagerFeaturesMap;

    @SerializedName("live_feature_manager_features_map")
    public Map<String, String> liveFeatureManagerFeaturesMap;

    @SerializedName("live_features_map")
    public Map<String, Boolean> liveFeatureMap;

    @SerializedName("live_recommend_info_features_map")
    public Map<String, Boolean> liveRecommendInfosMap;

    public final boolean getDisableResetFeatureMap() {
        return this.disableResetFeatureMap;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableFixLivePreviewTimeSum() {
        return this.enableFixLivePreviewTimeSum;
    }

    public final Map<String, String> getFeatureManagerFeaturesMap() {
        return this.featureManagerFeaturesMap;
    }

    public final Map<String, String> getLiveFeatureManagerFeaturesMap() {
        return this.liveFeatureManagerFeaturesMap;
    }

    public final Map<String, Boolean> getLiveFeatureMap() {
        return this.liveFeatureMap;
    }

    public final Map<String, Boolean> getLiveRecommendInfosMap() {
        return this.liveRecommendInfosMap;
    }

    public LiveShuffleSequenceConfig() {
        Boolean bool = Boolean.TRUE;
        this.liveFeatureMap = MapsKt__MapsKt.mapOf(TuplesKt.to("live_preview_time_sum", bool), TuplesKt.to("live_first_inner_time_sum", bool), TuplesKt.to("live_inner_time_sum", bool), TuplesKt.to("live_dislike", bool), TuplesKt.to("live_user_report", bool), TuplesKt.to("live_follow", bool), TuplesKt.to("live_gift_diamond", bool), TuplesKt.to("live_draw_to_next", bool), TuplesKt.to("room_type", bool), TuplesKt.to("live_index_in_session", bool), TuplesKt.to("refer_page", bool), TuplesKt.to("live_time_gap", bool), TuplesKt.to("live_duration", bool), TuplesKt.to("live_window_stay_duration", bool), TuplesKt.to("live_show_time", bool), TuplesKt.to("live_preview_enter_duration", bool), TuplesKt.to("live_preview_is_no_stream", bool), TuplesKt.to("live_inner_first_room_is_no_stream", bool), TuplesKt.to("live_inner_first_room_duration", bool), TuplesKt.to("live_download_speed", bool));
        this.liveRecommendInfosMap = MapsKt__MapsKt.mapOf(TuplesKt.to("live_content_his_cluster_5k", bool), TuplesKt.to("live_content_his_cluster_20w", bool), TuplesKt.to("live_content_cluster_500", bool), TuplesKt.to("live_content_cluster_5w", bool), TuplesKt.to("live_content_cluster_2k", bool), TuplesKt.to("live_content_abslot0", bool), TuplesKt.to("live_content_abslot2", bool), TuplesKt.to("live_content_abslot1", bool));
        this.liveFeatureManagerFeaturesMap = MapsKt__MapsKt.mapOf(TuplesKt.to("live_index_in_session", "live_index_in_session"), TuplesKt.to("refer_page", "homepage_hot_refer_page"));
        this.featureManagerFeaturesMap = MapsKt__MapsKt.mapOf(TuplesKt.to("live_index_in_session", "live_index_in_session"), TuplesKt.to("refer_page", "homepage_hot_refer_page"));
    }

    public final void setDisableResetFeatureMap(boolean z) {
        this.disableResetFeatureMap = z;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableFixLivePreviewTimeSum(boolean z) {
        this.enableFixLivePreviewTimeSum = z;
    }

    public final void setFeatureManagerFeaturesMap(Map<String, String> map) {
        this.featureManagerFeaturesMap = map;
    }

    public final void setLiveFeatureManagerFeaturesMap(Map<String, String> map) {
        this.liveFeatureManagerFeaturesMap = map;
    }

    public final void setLiveFeatureMap(Map<String, Boolean> map) {
        this.liveFeatureMap = map;
    }

    public final void setLiveRecommendInfosMap(Map<String, Boolean> map) {
        this.liveRecommendInfosMap = map;
    }
}
