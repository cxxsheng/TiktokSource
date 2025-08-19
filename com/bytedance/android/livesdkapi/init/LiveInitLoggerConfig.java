package com.bytedance.android.livesdkapi.init;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;

/* loaded from: classes37.dex */
public final class LiveInitLoggerConfig {

    @SerializedName("enable_report")
    public final boolean LIZ;

    @SerializedName("enable_error_report")
    public boolean LIZLLL;

    @SerializedName("error_report_to_slardar")
    public boolean LJFF;

    @SerializedName("error_report_to_tea")
    public boolean LJI;

    @SerializedName("enable_wait_task_report")
    public boolean LJIIIIZZ;

    @SerializedName("npe_service_white_list")
    public final ArrayList<String> LIZIZ = new ArrayList<>();

    @SerializedName("report_delay_time")
    public final long LIZJ = PageSessionHandleDelay.DEFAULT;

    @SerializedName("error_sample_rate")
    public int LJ = 10;

    @SerializedName("stack_max_length")
    public int LJII = 1500;

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public final ArrayList<String> LJI() {
        return this.LIZIZ;
    }

    public final long LJII() {
        return this.LIZJ;
    }

    public final int LJIIIIZZ() {
        return this.LJII;
    }
}
