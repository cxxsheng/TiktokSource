package com.ss.android.ugc.playerkit.exp.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes36.dex */
public final class AdaptiveBrightParam {

    @SerializedName("ambient_max")
    public final float ambientMax;

    @SerializedName("ambient_min")
    public final float ambientMin;

    @SerializedName("ambient_response_enabled")
    public final int ambientResponseEnabled;

    @SerializedName("beta1")
    public final float beta1;

    @SerializedName("beta2")
    public final float beta2;

    @SerializedName("brightness_reference")
    public final float brightnessReference;

    @SerializedName("disable_when_open_auto_bright")
    public final int disableWhenOpenAutoBright;

    @SerializedName("enable")
    public final int enable;

    @SerializedName("env_brightness_reference")
    public final float envBrightnessReference;

    @SerializedName("global_max")
    public final float globalMax;

    @SerializedName("global_min")
    public final float globalMin;

    @SerializedName("k_std")
    public final float kStd;

    @SerializedName("lower_diff")
    public final float lowerDiff;

    @SerializedName("upper_diff")
    public final float upperDiff;

    @SerializedName("video_max")
    public final float videoMax;

    @SerializedName("video_min")
    public final float videoMin;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.enable), Integer.valueOf(this.disableWhenOpenAutoBright), Integer.valueOf(this.ambientResponseEnabled), Float.valueOf(this.brightnessReference), Float.valueOf(this.envBrightnessReference), Float.valueOf(this.beta1), Float.valueOf(this.beta2), Float.valueOf(this.ambientMin), Float.valueOf(this.ambientMax), Float.valueOf(this.videoMin), Float.valueOf(this.videoMax), Float.valueOf(this.globalMin), Float.valueOf(this.globalMax), Float.valueOf(this.kStd), Float.valueOf(this.upperDiff), Float.valueOf(this.lowerDiff)};
    }

    public final AdaptiveBrightParam copy(int i, int i2, int i3, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        return new AdaptiveBrightParam(i, i2, i3, f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AdaptiveBrightParam) {
            return CheckNpe.checkEqual(((AdaptiveBrightParam) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AdaptiveBrightParam:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final float getAmbientMax() {
        return this.ambientMax;
    }

    public final float getAmbientMin() {
        return this.ambientMin;
    }

    public final int getAmbientResponseEnabled() {
        return this.ambientResponseEnabled;
    }

    public final float getBeta1() {
        return this.beta1;
    }

    public final float getBeta2() {
        return this.beta2;
    }

    public final float getBrightnessReference() {
        return this.brightnessReference;
    }

    public final int getDisableWhenOpenAutoBright() {
        return this.disableWhenOpenAutoBright;
    }

    public final int getEnable() {
        return this.enable;
    }

    public final float getEnvBrightnessReference() {
        return this.envBrightnessReference;
    }

    public final float getGlobalMax() {
        return this.globalMax;
    }

    public final float getGlobalMin() {
        return this.globalMin;
    }

    public final float getKStd() {
        return this.kStd;
    }

    public final float getLowerDiff() {
        return this.lowerDiff;
    }

    public final float getUpperDiff() {
        return this.upperDiff;
    }

    public final float getVideoMax() {
        return this.videoMax;
    }

    public final float getVideoMin() {
        return this.videoMin;
    }

    public AdaptiveBrightParam() {
        this(0, 0, 0, 128.0f, 500.0f, 0.5f, 0.5f, 0.0f, 2.0f, 0.0f, 2.0f, 0.0f, 2.0f, 1.0f, 0.0f, 0.0f);
    }

    public AdaptiveBrightParam(int i, int i2, int i3, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        this.enable = i;
        this.disableWhenOpenAutoBright = i2;
        this.ambientResponseEnabled = i3;
        this.brightnessReference = f;
        this.envBrightnessReference = f2;
        this.beta1 = f3;
        this.beta2 = f4;
        this.ambientMin = f5;
        this.ambientMax = f6;
        this.videoMin = f7;
        this.videoMax = f8;
        this.globalMin = f9;
        this.globalMax = f10;
        this.kStd = f11;
        this.upperDiff = f12;
        this.lowerDiff = f13;
    }
}
