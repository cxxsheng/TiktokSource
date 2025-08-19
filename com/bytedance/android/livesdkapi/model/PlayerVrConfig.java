package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class PlayerVrConfig {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("background_img_enable")
    public final boolean LIZIZ;

    @SerializedName("subcamera_bg_img_enable")
    public final boolean LIZJ;

    @SerializedName("vpaas_resolution_disable")
    public final boolean LIZLLL;

    @SerializedName("background_img_url")
    public final String LJ;

    @SerializedName("background_img_only_180")
    public final boolean LJFF;

    @SerializedName("background_img_pico_180")
    public final String LJI;

    @SerializedName("vr_sensor_smooth_factor")
    public float LJII;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final float LJI() {
        return this.LJII;
    }

    public final boolean getVpaasResolutionDisable() {
        return this.LIZLLL;
    }

    public PlayerVrConfig() {
        this(true, true, true, true, "", true, "", -1.0f);
    }

    public PlayerVrConfig(boolean z, boolean z2, boolean z3, boolean z4, String str, boolean z5, String str2, float f) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = str;
        this.LJFF = z5;
        this.LJI = str2;
        this.LJII = f;
    }
}
