package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class SurfaceViewSmoothConfig {

    @SerializedName("support_surface_smooth_enter")
    public final boolean supportSurfaceSmoothEnter;

    public final boolean getSupportSurfaceSmoothEnter() {
        return this.supportSurfaceSmoothEnter;
    }

    public SurfaceViewSmoothConfig() {
        this(false);
    }

    public SurfaceViewSmoothConfig(boolean z) {
        this.supportSurfaceSmoothEnter = z;
    }
}
