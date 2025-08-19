package com.bytedance.ies.motion;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class UTurnParam {

    @SerializedName("uturn_threshold")
    public int uTurnThreshold = 3;

    @SerializedName("debounce")
    public int debounce = 3;

    @SerializedName("debounce_pool_size")
    public int debouncePoolSize = 6;

    @SerializedName("allow_continue_not_accelerate_count")
    public int allowContinueNotAccelerateCount = 15;

    @SerializedName("skip_min_acceleration")
    public float skipMinAcceleration = 1.0f;

    public final boolean checkValid() {
        return true;
    }

    public final int getAllowContinueNotAccelerateCount() {
        return this.allowContinueNotAccelerateCount;
    }

    public final int getDebounce() {
        return this.debounce;
    }

    public final int getDebouncePoolSize() {
        return this.debouncePoolSize;
    }

    public final float getSkipMinAcceleration() {
        return this.skipMinAcceleration;
    }

    public final int getUTurnThreshold() {
        return this.uTurnThreshold;
    }

    public final void setAllowContinueNotAccelerateCount(int i) {
        this.allowContinueNotAccelerateCount = i;
    }

    public final void setDebounce(int i) {
        this.debounce = i;
    }

    public final void setDebouncePoolSize(int i) {
        this.debouncePoolSize = i;
    }

    public final void setSkipMinAcceleration(float f) {
        this.skipMinAcceleration = f;
    }

    public final void setUTurnThreshold(int i) {
        this.uTurnThreshold = i;
    }
}
