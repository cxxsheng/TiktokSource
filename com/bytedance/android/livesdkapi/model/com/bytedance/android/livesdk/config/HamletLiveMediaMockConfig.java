package com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class HamletLiveMediaMockConfig {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("resolution")
    public int LIZIZ = 1080;

    @SerializedName("maxBitrate")
    public int LIZJ = 5000000;

    @SerializedName("minBitrate")
    public int LIZLLL = 2500000;

    @SerializedName("defaultBitrate")
    public int LJ = 3600000;

    @SerializedName("fps")
    public int LJFF = 30;

    @SerializedName("resolution_1080_config")
    public String LJI = "1920x1080";

    @SerializedName("resolution_720_config")
    public String LJII = "1080x720";

    public final int LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final String getResolution1080Config() {
        return this.LJI;
    }
}
