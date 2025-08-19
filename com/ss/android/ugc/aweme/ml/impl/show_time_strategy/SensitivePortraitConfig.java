package com.ss.android.ugc.aweme.ml.impl.show_time_strategy;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class SensitivePortraitConfig {

    @SerializedName("click_ratio_threshold")
    public float clickRatioThreshold;

    @SerializedName("continue_close_threshold")
    public int continueCloseThreshold = 3;

    @SerializedName("show_cnt_threshold")
    public float showCntThreshold = 3.0f;

    @SerializedName("close_ratio_threshold")
    public float closeRatioThreshold = 1.0f;

    public final float getClickRatioThreshold() {
        return this.clickRatioThreshold;
    }

    public final float getCloseRatioThreshold() {
        return this.closeRatioThreshold;
    }

    public final int getContinueCloseThreshold() {
        return this.continueCloseThreshold;
    }

    public final float getShowCntThreshold() {
        return this.showCntThreshold;
    }

    public final void setClickRatioThreshold(float f) {
        this.clickRatioThreshold = f;
    }

    public final void setCloseRatioThreshold(float f) {
        this.closeRatioThreshold = f;
    }

    public final void setContinueCloseThreshold(int i) {
        this.continueCloseThreshold = i;
    }

    public final void setShowCntThreshold(float f) {
        this.showCntThreshold = f;
    }
}
