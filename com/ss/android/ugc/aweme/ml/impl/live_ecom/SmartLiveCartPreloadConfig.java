package com.ss.android.ugc.aweme.ml.impl.live_ecom;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public final class SmartLiveCartPreloadConfig extends SmartSceneConfig {

    @SerializedName("view_threshold")
    public float viewThreshold;

    public final float getViewThreshold() {
        return this.viewThreshold;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartLiveCartPreloadConfig() {
        setScene("smart_live_cart_preload");
        this.outType = "regression";
        this.nextRealCnt = 1;
        this.runDelay = 200L;
        this.viewThreshold = 0.5f;
    }

    public final void setViewThreshold(float f) {
        this.viewThreshold = f;
    }
}
