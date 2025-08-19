package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes52.dex */
public final class LiveInnerCheckLiveConfig {

    @SerializedName("push_check_enable")
    public boolean LIZ;

    @SerializedName("hot_update_enable")
    public boolean LIZJ;

    @SerializedName("change_request")
    public boolean LJFF;

    @SerializedName("remove_optimize")
    public boolean LJII;

    @SerializedName("hot_update_opt")
    public boolean LJIIIZ;

    @SerializedName("use_bytelink")
    public boolean LJIIJ;

    @SerializedName("http_request_delay_time")
    public int LIZIZ = 2;

    @SerializedName("hot_update_type")
    public int LIZLLL = -1;

    @SerializedName("hot_update_interval")
    public int LJ = 30;

    @SerializedName("enter_from_limit")
    public boolean LJI = true;

    @SerializedName("live_entrance_list")
    public List<String> LJIIIIZZ = CollectionsKt__CollectionsKt.emptyList();

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LJIIIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final List<String> LJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final boolean LJI() {
        return this.LJII;
    }

    public final boolean LJII() {
        return this.LJIIJ;
    }

    public final boolean getHotUpdateEnable() {
        return this.LIZJ;
    }

    public final int getHotUpdateInterval() {
        return this.LJ;
    }

    public final int getHttpRequestDelayTime() {
        return this.LIZIZ;
    }
}
