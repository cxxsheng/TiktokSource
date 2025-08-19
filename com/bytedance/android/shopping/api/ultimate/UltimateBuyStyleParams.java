package com.bytedance.android.shopping.api.ultimate;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class UltimateBuyStyleParams implements Serializable {

    @SerializedName("height_percent")
    public final int heightPercent;

    @SerializedName("mask_background_color")
    public final Float maskAlpha;

    public final int getHeightPercent() {
        return this.heightPercent;
    }

    public final Float getMaskAlpha() {
        return this.maskAlpha;
    }

    public UltimateBuyStyleParams() {
        this(73, Float.valueOf(0.5f));
    }

    public UltimateBuyStyleParams(int i, Float f) {
        this.heightPercent = i;
        this.maskAlpha = f;
    }
}
