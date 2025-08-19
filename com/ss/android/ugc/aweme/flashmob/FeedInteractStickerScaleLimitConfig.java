package com.ss.android.ugc.aweme.flashmob;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes10.dex */
public final class FeedInteractStickerScaleLimitConfig {

    @SerializedName("scale_min")
    public final float scaleMin = 0.4f;

    @SerializedName("scale_max")
    public final float scaleMax = 1.25f;

    public final float getScaleMax() {
        return this.scaleMax;
    }

    public final float getScaleMin() {
        return this.scaleMin;
    }
}
