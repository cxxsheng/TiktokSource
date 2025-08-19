package com.bytedance.android.livesdk.performance;

import X.C13KL;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes39.dex */
public class LiveDegradeThresholdSetting {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("lintEnable")
    public boolean LIZIZ;

    @SerializedName("enablePerformance")
    public boolean LIZJ;

    @SerializedName("enableLowPower")
    public boolean LIZLLL;

    @SerializedName("enableUnitm")
    public boolean LJ;

    @SerializedName("enable_ui_rate")
    public boolean LJFF;

    @SerializedName("batteryLevel")
    public int LJI;

    @SerializedName("recover_duration")
    public long LJII;

    @SerializedName("degrade_lev1")
    public C13KL LJIIIIZZ;

    @SerializedName("degrade_lev2")
    public C13KL LJIIIZ;

    @SerializedName("anchor_degrade_setting")
    public AnchorDegradeSetting anchorDegradeSetting;

    @SerializedName("enableAnchor")
    public boolean enableAnchor;

    /* loaded from: classes49.dex */
    public static class AnchorDegradeSetting {

        @SerializedName("anchorRecoverDuration")
        public long anchorRecoverDuration;

        @SerializedName("previewFpsDeviation")
        public float previewFpsDeviation;

        @SerializedName("previewFpsDuration")
        public long previewFpsDuration;

        @SerializedName("temperatureAnchor")
        public float temperatureAnchor;

        @SerializedName("temperatureDuration")
        public long temperatureDuration;

        @SerializedName("uiStallSeriousCount")
        public int uiStallSeriousCount;
    }
}
