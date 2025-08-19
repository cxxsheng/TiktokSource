package com.ss.android.ugc.aweme.feature.ab;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public class PortraitsCenterOptConfig {

    @SerializedName("cold_gap")
    public int coldGap = 3000;

    @SerializedName("opt_code")
    public int optCode;

    public final int getColdGap() {
        return this.coldGap;
    }

    public final int getOptCode() {
        return this.optCode;
    }

    public final void setColdGap(int i) {
        this.coldGap = i;
    }

    public final void setOptCode(int i) {
        this.optCode = i;
    }
}
