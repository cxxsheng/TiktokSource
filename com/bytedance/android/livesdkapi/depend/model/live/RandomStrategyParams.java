package com.bytedance.android.livesdkapi.depend.model.live;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes27.dex */
public final class RandomStrategyParams {

    @SerializedName("min_random_ms")
    public final Long LIZ;

    @SerializedName("max_random_ms")
    public final Long LIZIZ;

    public final Long getMaxRandomMS() {
        return this.LIZIZ;
    }

    public final Long getMinRandomMS() {
        return this.LIZ;
    }
}
