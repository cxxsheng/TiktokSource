package com.ss.android.ugc.aweme.image.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes32.dex */
public final class FrescoAutoSrConfig {

    @SerializedName("enable_auto_sr")
    public Boolean enableAutoSr = Boolean.FALSE;

    @SerializedName("sr")
    public Float sr = Float.valueOf(0.0f);

    public final Boolean getEnableAutoSr() {
        return this.enableAutoSr;
    }

    public final Float getSr() {
        return this.sr;
    }

    public final void setEnableAutoSr(Boolean bool) {
        this.enableAutoSr = bool;
    }

    public final void setSr(Float f) {
        this.sr = f;
    }
}
