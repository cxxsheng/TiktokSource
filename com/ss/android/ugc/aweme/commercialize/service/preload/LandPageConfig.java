package com.ss.android.ugc.aweme.commercialize.service.preload;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LandPageConfig implements Serializable {

    @SerializedName("is_enable_animator_opt")
    public boolean isEnable;

    @SerializedName("loading_height")
    public float loadingHeight = 2.0f;

    @SerializedName("loading_color")
    public String loadingColor = "#FFEBA825";

    public final String getLoadingColor() {
        return this.loadingColor;
    }

    public final float getLoadingHeight() {
        return this.loadingHeight;
    }

    public final boolean isEnable() {
        return this.isEnable;
    }

    public final void setEnable(boolean z) {
        this.isEnable = z;
    }

    public final void setLoadingHeight(float f) {
        this.loadingHeight = f;
    }

    public final void setLoadingColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loadingColor = str;
    }
}
