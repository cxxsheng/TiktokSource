package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class PlayerModularizationConfig {

    @SerializedName("enable_v1")
    public final boolean enableV1;

    @SerializedName("enable_v2")
    public final boolean enableV2;

    public final boolean getEnableV1() {
        return this.enableV1;
    }

    public final boolean getEnableV2() {
        return this.enableV2;
    }

    public PlayerModularizationConfig() {
        this(true, false);
    }

    public PlayerModularizationConfig(boolean z, boolean z2) {
        this.enableV1 = z;
        this.enableV2 = z2;
    }
}
