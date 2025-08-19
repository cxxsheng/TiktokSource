package com.ss.android.ugc.aweme.image.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes32.dex */
public final class FrescoFadeDurationConfig {

    @SerializedName("global_fade_duration")
    public Integer globalFadeDuration = 150;

    @SerializedName("was_immediate")
    public Boolean wasImmediate = Boolean.FALSE;

    public final Integer getGlobalFadeDuration() {
        return this.globalFadeDuration;
    }

    public final Boolean getWasImmediate() {
        return this.wasImmediate;
    }

    public final void setGlobalFadeDuration(Integer num) {
        this.globalFadeDuration = num;
    }

    public final void setWasImmediate(Boolean bool) {
        this.wasImmediate = bool;
    }
}
