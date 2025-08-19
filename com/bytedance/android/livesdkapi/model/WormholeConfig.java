package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes16.dex */
public class WormholeConfig {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("enter_delay")
    public long LIZIZ;

    @SerializedName("survive_time")
    public long LIZJ;

    @SerializedName("use_ai")
    public boolean LIZLLL;

    @SerializedName("use_abr")
    public boolean LJ;

    @SerializedName("support_type")
    public int LJFF;

    @SerializedName("first_frame_limit")
    public boolean LJI;

    @SerializedName("enter_success_limit")
    public boolean LJII;

    @SerializedName("widget_load_limit")
    public boolean LJIIIIZZ;

    @SerializedName("enable_no_stream_check")
    public boolean LJIIIZ;

    @SerializedName("no_stream_check_delay_time")
    public long LJIIJ;

    @SerializedName("no_stream_check_scene")
    public List<String> LJIIJJI = new ArrayList();

    @SerializedName("good_net_grade")
    public List<Integer> LJIIL = new ArrayList(Arrays.asList(7, 8));

    @SerializedName("stream_limit_end_time")
    public int mStreamLimitEndTime;

    @SerializedName("stream_limit_start_time")
    public int mStreamLimitStartTime;
}
