package com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public final class FirstScreenOptConfig {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("record_widget")
    public boolean LIZIZ;

    @SerializedName("load_component_opt")
    public boolean LIZJ;

    @SerializedName("fs_cost_record_opt")
    public boolean LIZLLL;

    @SerializedName("delay_init_revenue")
    public boolean LJ;

    @SerializedName("is_filter_click")
    public boolean LJFF;

    @SerializedName("is_filter_multi")
    public boolean LJI = true;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LJI;
    }

    public final boolean getDelayInitRevenue() {
        return this.LJ;
    }
}
