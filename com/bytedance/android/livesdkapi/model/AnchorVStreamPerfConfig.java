package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes8.dex */
public final class AnchorVStreamPerfConfig {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("interval")
    public final long LIZIZ = 180;

    @SerializedName("cal_counts")
    public final int LIZJ = 10;

    @SerializedName("stream")
    public final Map<String, Integer> LIZLLL = MapsKt__MapsKt.emptyMap();

    @SerializedName("effect")
    public final Map<String, Integer> LJ = MapsKt__MapsKt.emptyMap();

    public final Map<String, Integer> getEffectList() {
        return this.LJ;
    }

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final long getInterval() {
        return this.LIZIZ;
    }

    public final Map<String, Integer> getStreamList() {
        return this.LIZLLL;
    }

    public final int getRealCalTimes() {
        int i = this.LIZJ;
        if (i < 0) {
            return 1;
        }
        if (i <= 30) {
            return i;
        }
        return 30;
    }
}
