package com.bytedance.android.livesdkapi.model;

import X.C0ZR3;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PlayerShareConfig {
    public static final C0ZR3 Companion = new Object() { // from class: X.0ZR3
    };

    @SerializedName("check_share_scene_enable")
    public final boolean checkShareSceneEnable;

    @SerializedName("client_dynamic_update_in_pool")
    public final boolean clientDynamicUpdateInPool;

    @SerializedName("delay_stop_or_release_interval")
    public final long delayStopOrReleaseInterval;

    @SerializedName("disable_delay_stop_or_release_scenes")
    public final List<String> disableDelayStopOrReleaseScenes;

    @SerializedName("disable_share_from_other_scenes")
    public final List<String> disableShareFromOtherScenes;

    @SerializedName("disable_share_to_other_scenes")
    public final List<String> disableShareToOtherScenes;

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("enable_direct_stop_when_stream")
    public final boolean enableDirectStopWhenStream;

    @SerializedName("enable_optimized_share_route")
    public final List<String> enableOptimizedShareRoute;

    @SerializedName("enable_share_optimize_strategy_scene")
    public final List<String> enableShareOptimizeStrategyScenes;

    @SerializedName("jump_same_stream_scene")
    public final List<String> jumpSameStreamScenes;

    @SerializedName("lynx_share_player_adapter")
    public final boolean lynxSharePlayerAdapter;

    @SerializedName("optimize_delay_stop")
    public final boolean optimizeDelayStop;

    @SerializedName("resume_with_last_frame_bitmap")
    public final boolean resumeWithLastFrameBitmap;

    @SerializedName("share_optimize_strategy")
    public final int shareOptimizerStrategy;

    @SerializedName("smooth_leave_room")
    public final boolean smoothLeaveRoom;

    public final boolean getCheckShareSceneEnable() {
        return this.checkShareSceneEnable;
    }

    public final boolean getClientDynamicUpdateInPool() {
        return this.clientDynamicUpdateInPool;
    }

    public final long getDelayStopOrReleaseInterval() {
        return this.delayStopOrReleaseInterval;
    }

    public final List<String> getDisableDelayStopOrReleaseScenes() {
        return this.disableDelayStopOrReleaseScenes;
    }

    public final List<String> getDisableShareFromOtherScenes() {
        return this.disableShareFromOtherScenes;
    }

    public final List<String> getDisableShareToOtherScenes() {
        return this.disableShareToOtherScenes;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableDirectStopWhenStream() {
        return this.enableDirectStopWhenStream;
    }

    public final List<String> getEnableOptimizedShareRoute() {
        return this.enableOptimizedShareRoute;
    }

    public final List<String> getEnableShareOptimizeStrategyScenes() {
        return this.enableShareOptimizeStrategyScenes;
    }

    public final List<String> getJumpSameStreamScenes() {
        return this.jumpSameStreamScenes;
    }

    public final boolean getLynxSharePlayerAdapter() {
        return this.lynxSharePlayerAdapter;
    }

    public final boolean getOptimizeDelayStop() {
        return this.optimizeDelayStop;
    }

    public final boolean getResumeWithLastFrameBitmap() {
        return this.resumeWithLastFrameBitmap;
    }

    public final int getShareOptimizerStrategy() {
        return this.shareOptimizerStrategy;
    }

    public final boolean getSmoothLeaveRoom() {
        return this.smoothLeaveRoom;
    }

    public PlayerShareConfig() {
        this(true, 0, new ArrayList(), new ArrayList(), 100L, false, new ArrayList(), new ArrayList(), false, new ArrayList(), true, false, false, false);
    }

    public PlayerShareConfig(boolean z, int i, List<String> enableOptimizedShareRoute, List<String> enableShareOptimizeStrategyScenes, long j, boolean z2, List<String> list, List<String> list2, boolean z3, List<String> list3, boolean z4, boolean z5, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(enableOptimizedShareRoute, "enableOptimizedShareRoute");
        Intrinsics.checkNotNullParameter(enableShareOptimizeStrategyScenes, "enableShareOptimizeStrategyScenes");
        this.enable = z;
        this.shareOptimizerStrategy = i;
        this.enableOptimizedShareRoute = enableOptimizedShareRoute;
        this.enableShareOptimizeStrategyScenes = enableShareOptimizeStrategyScenes;
        this.delayStopOrReleaseInterval = j;
        this.resumeWithLastFrameBitmap = z2;
        this.disableShareToOtherScenes = list;
        this.disableShareFromOtherScenes = list2;
        this.smoothLeaveRoom = z3;
        this.disableDelayStopOrReleaseScenes = list3;
        this.enableDirectStopWhenStream = z4;
        this.lynxSharePlayerAdapter = z5;
        this.checkShareSceneEnable = z6;
        this.clientDynamicUpdateInPool = z7;
        LivePlayerScene.LIZ.getClass();
        this.jumpSameStreamScenes = CollectionsKt__CollectionsKt.arrayListOf(LivePlayerScene.LJIJJ.LIZJ);
    }
}
