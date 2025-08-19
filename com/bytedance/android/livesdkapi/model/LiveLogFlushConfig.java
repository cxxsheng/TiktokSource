package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class LiveLogFlushConfig {

    @SerializedName("enable_preview_click")
    public boolean LIZ;

    @SerializedName("enable_preview_duration")
    public boolean LIZIZ;

    @SerializedName("enable_preview_duration_limit")
    public long LIZJ = 60000;

    @SerializedName("enable_draw_duration_onemin")
    public boolean mEnableDrawDurationOnemin;

    @SerializedName("enable_draw_exit_room")
    public boolean mEnableDrawExitRoom;
}
