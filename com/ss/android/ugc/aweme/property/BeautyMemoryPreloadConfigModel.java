package com.ss.android.ugc.aweme.property;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BeautyMemoryPreloadConfigModel {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_shoot_way")
    public String enableShootWay = "direct_shoot";

    @SerializedName("preload_mini_gap")
    public long preloadMiniGap = 5000;

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getEnableShootWay() {
        return this.enableShootWay;
    }

    public final long getPreloadMiniGap() {
        return this.preloadMiniGap;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setPreloadMiniGap(long j) {
        this.preloadMiniGap = j;
    }

    public final void setEnableShootWay(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enableShootWay = str;
    }
}
