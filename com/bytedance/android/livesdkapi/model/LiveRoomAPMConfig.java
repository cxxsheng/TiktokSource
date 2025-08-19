package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes16.dex */
public final class LiveRoomAPMConfig {

    @SerializedName("upload_ping_room_level")
    public int LJ;

    @SerializedName("enable_live_write_alog_i")
    public boolean LJI;

    @SerializedName("enable_live_write_alog_e")
    public boolean LJII;

    @SerializedName("enable_live_room_apm")
    public boolean LIZ = true;

    @SerializedName("upload_enter_room_level")
    public int LIZIZ = 2;

    @SerializedName("enter_room_timeout")
    public int LIZJ = 10000;

    @SerializedName("upload_exit_room_level")
    public int LIZLLL = 2;

    @SerializedName("upload_ping_time")
    public int LJFF = 300000;

    @SerializedName("black_event_name")
    public List<String> LJIIIIZZ = new ArrayList<String>() { // from class: com.bytedance.android.livesdkapi.model.LiveRoomAPMConfig.1
        {
            add("player event:illegal_call");
            add("player event:demux_stall");
        }
    };

    @SerializedName("max_event_size")
    public int LJIIIZ = 50;

    @SerializedName("upload_exit_trace")
    public int LJIIJ = 1;
}
