package com.ss.android.ugc.aweme.discover.absettings;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes50.dex */
public final class SRSharpConfig {

    @SerializedName("enable_sr")
    public boolean enableSR;

    @SerializedName("enable_sharp")
    public boolean enableSharp;

    @SerializedName("scale_type")
    public float scaleType;

    @SerializedName("sharp_level")
    public int sharpLevel;

    public final boolean getEnableSR() {
        return this.enableSR;
    }

    public final boolean getEnableSharp() {
        return this.enableSharp;
    }

    public final float getScaleType() {
        return this.scaleType;
    }

    public final int getSharpLevel() {
        return this.sharpLevel;
    }

    public final void setEnableSR(boolean z) {
        this.enableSR = z;
    }

    public final void setEnableSharp(boolean z) {
        this.enableSharp = z;
    }

    public final void setScaleType(float f) {
        this.scaleType = f;
    }

    public final void setSharpLevel(int i) {
        this.sharpLevel = i;
    }
}
