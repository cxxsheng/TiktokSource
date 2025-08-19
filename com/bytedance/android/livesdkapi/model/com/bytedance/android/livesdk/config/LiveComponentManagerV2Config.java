package com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public final class LiveComponentManagerV2Config {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("other_scene_enable")
    public boolean LIZIZ;

    @SerializedName("room_scene_enable")
    public boolean LIZJ;

    @SerializedName("room_scene_merge_enable")
    public boolean LIZLLL;

    @SerializedName("room_scene_scheduler_enable")
    public boolean LJ;

    @SerializedName("widget_manager_lifecycle_delegate_enable")
    public boolean LJI;

    @SerializedName("load_element_filter_enable")
    public boolean LJII;

    @SerializedName("double_check_canload_enable")
    public boolean LJIIIIZZ;

    @SerializedName("full_log_enable")
    public boolean LJIIIZ;

    @SerializedName("fragment_reset_enable")
    public boolean LJIILIIL;

    @SerializedName("scheduler_load_result_timeout")
    public long LJFF = 1500;

    @SerializedName("scheduler_roomenter_condition")
    public boolean LJIIJ = true;

    @SerializedName("scheduler_prioritylevel_check_enable")
    public boolean LJIIJJI = true;

    @SerializedName("componentx_fragment_task_enable")
    public boolean LJIIL = true;

    public final boolean LIZ() {
        return this.LJIIL;
    }

    public final boolean LIZIZ() {
        return this.LJIILIIL;
    }

    public final boolean LIZJ() {
        return this.LJIIIZ;
    }

    public final boolean LIZLLL() {
        return this.LJIIJJI;
    }

    public final boolean LJ() {
        return this.LJIIJ;
    }

    public final boolean LJFF() {
        return this.LJIIIIZZ;
    }

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final boolean getEnableLoadElementFilter() {
        return this.LJII;
    }

    public final boolean getEnableOtherScene() {
        return this.LIZIZ;
    }

    public final boolean getEnableRoomScene() {
        return this.LIZJ;
    }

    public final boolean getEnableRoomSceneMerge() {
        return this.LIZLLL;
    }

    public final boolean getEnableRoomSceneScheduler() {
        return this.LJ;
    }

    public final boolean getEnableWidgetManagerLifecycleDelegate() {
        return this.LJI;
    }

    public final long getSchedulerLoadResultTimeout() {
        return this.LJFF;
    }
}
