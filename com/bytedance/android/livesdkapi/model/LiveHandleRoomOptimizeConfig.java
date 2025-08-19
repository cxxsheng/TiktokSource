package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class LiveHandleRoomOptimizeConfig {

    @SerializedName("enable_cache")
    public boolean LIZ;

    @SerializedName("repeat_analyse_optimize")
    public boolean LIZIZ;

    @SerializedName("same_room_optimize")
    public boolean LIZJ;

    @SerializedName("delay_time")
    public long LIZLLL = 500;

    @SerializedName("handle_room_explicit_info")
    public boolean LJ;

    public final boolean LIZ() {
        return this.LJ;
    }

    public final long getDelayTime() {
        return this.LIZLLL;
    }

    public final boolean getEnableCache() {
        return this.LIZ;
    }

    public final boolean getRepeatAnalyseOptimize() {
        return this.LIZIZ;
    }

    public final boolean getSameRoomOptimize() {
        return this.LIZJ;
    }
}
