package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public final class LiveFansGroupShareShowConfig {

    @SerializedName("share_show")
    public boolean LIZ;

    @SerializedName("appear_time")
    public int LIZIZ = 60;

    public final int getAppearTime() {
        return this.LIZIZ;
    }

    public final boolean getShareShow() {
        return this.LIZ;
    }
}
