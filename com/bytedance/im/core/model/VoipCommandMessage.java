package com.bytedance.im.core.model;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes37.dex */
public class VoipCommandMessage {

    @SerializedName("from_user_id")
    public long LIZ;

    @SerializedName("to_user_id")
    public long LIZIZ;

    @SerializedName("room_id")
    public long LIZJ;

    @SerializedName("payload_type")
    public int LIZLLL;

    @SerializedName("sequence_id")
    public long LJ;

    @SerializedName("device_id")
    public long LJFF;

    @SerializedName("trace_info")
    public JsonElement LJI;

    @SerializedName("call_info")
    public JsonElement LJII;

    @SerializedName("individual")
    public JsonElement LJIIIIZZ;

    public final JsonElement LIZ() {
        return this.LJII;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final JsonElement LIZJ() {
        return this.LJIIIIZZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LIZJ;
    }

    public final long LJFF() {
        return this.LJ;
    }

    public final long LJI() {
        return this.LIZIZ;
    }

    public final JsonElement LJII() {
        return this.LJI;
    }
}
