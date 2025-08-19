package com.ss.android.ugc.aweme.ml.ab;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class OHROptimizationConfig {

    @SerializedName("misoperation_detect")
    public boolean enabledMisoperationDetect;

    @SerializedName("refresh_opt_type")
    public int refreshOptType;

    public final boolean getEnabledMisoperationDetect() {
        return this.enabledMisoperationDetect;
    }

    public final int getRefreshOptType() {
        return this.refreshOptType;
    }

    public final void setEnabledMisoperationDetect(boolean z) {
        this.enabledMisoperationDetect = z;
    }

    public final void setRefreshOptType(int i) {
        this.refreshOptType = i;
    }
}
