package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes37.dex */
public final class IMSdkOptions {

    @SerializedName("is_open")
    public boolean LIZ;

    @SerializedName("time_out_mills")
    public int LIZLLL;

    @SerializedName("http_control")
    public int LJI;

    @SerializedName("retry_interval")
    public int LIZIZ = 2500;

    @SerializedName("ws_retry_times")
    public int LIZJ = 2;

    @SerializedName("http_max_retry")
    public int LJ = 2;

    @SerializedName("http_retry_interval")
    public int LJFF = 1000;

    @SerializedName("protect_timeout")
    public long LJII = 30000;

    public final void LJIIIIZZ() {
        this.LJ = 0;
    }

    public final void LJIIJJI() {
        this.LIZJ = 3;
    }

    public final int LIZ() {
        return this.LJI;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final long LIZJ() {
        return this.LJII;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final boolean LJII() {
        return this.LIZ;
    }

    public final void LJIIIZ() {
        this.LJFF = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
    }

    public final void LJIIJ() {
        this.LIZIZ = 1000;
    }
}
